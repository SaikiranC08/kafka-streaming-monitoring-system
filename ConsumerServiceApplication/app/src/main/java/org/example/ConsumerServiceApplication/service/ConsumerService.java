package org.example.ConsumerServiceApplication.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Counter;
import org.example.ConsumerServiceApplication.dto.MessageDto;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    private final Counter buyCounter;
    private final Counter confirmCounter;
    private final Counter cancelCounter;
    private final ObjectMapper mapper = new ObjectMapper();

//    public ConsumerService(MeterRegistry registry) {
//        this.buyCounter = Counter.builder("app.events.buy.count")
//                .description("Buy button clicks")
//                .register(registry);
//
//        this.confirmCounter = Counter.builder("app.events.confirm.count")
//                .description("Confirm clicks")
//                .register(registry);
//
//        this.cancelCounter = Counter.builder("app.events.cancel.count")
//                .description("Cancel clicks")
//                .register(registry);
//    }

    public ConsumerService(MeterRegistry registry) {
        this.buyCounter = Counter.builder("buy_total")
                .description("Buy button clicks")
                .register(registry);
        this.confirmCounter = Counter.builder("confirm_total")
                .description("Confirm clicks")
                .register(registry);
        this.cancelCounter = Counter.builder("cancel_total")
                .description("Cancel clicks")
                .register(registry);
    }

    // This version safely reads raw JSON and converts it into MessageDto if possible
    @KafkaListener(topics = "purchase", groupId = "consumer-group-1")
    public void consume(String messageJson) {
        System.out.println("✅ Raw message received: " + messageJson);
        try {
            MessageDto message = mapper.readValue(messageJson, MessageDto.class);
            System.out.println("🎯 Parsed MessageDto: " + message);

            if (message.getType() == null) return;

            switch (message.getType().toLowerCase()) {
                case "buy_clicked":
                    buyCounter.increment();
                    break;
                case "confirmed":
                    confirmCounter.increment();
                    break;
                case "cancelled":
                    cancelCounter.increment();
                    break;
                default:
                    System.out.println("⚠️ Unknown event type: " + message.getType());
                    break;
            }
        } catch (Exception e) {
            System.err.println("❌ Error parsing message JSON: " + e.getMessage());
        }
    }
}
