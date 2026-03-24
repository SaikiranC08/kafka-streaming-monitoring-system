package org.example.producerserviceapplication.controller;



import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.producerserviceapplication.dto.PurchaseEvent;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;
import io.micrometer.core.instrument.MeterRegistry;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*") // change to your frontend origin in prod
public class ProducerController {

    private final KafkaTemplate<String,String> kafka;
    private final ObjectMapper mapper = new ObjectMapper();
    private final MeterRegistry meterRegistry;


    //so everytime this both class must be used and implement
    public ProducerController(KafkaTemplate<String,String> kafka,MeterRegistry meterRegistry){
        this.kafka = kafka;
        this.meterRegistry = meterRegistry;
    }

    //logic to send message to kafka [for all - buy,confirm and cancel]
    private void sendEvent(PurchaseEvent e){
        try {
            String payload = mapper.writeValueAsString(e);
            kafka.send("purchase",e.getSessionId(),payload);
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    //handling buy button clicked event
    @PostMapping("/buy")
    public ResponseEntity<?> buy(@RequestBody Map<String,Object> body){
        String sessionId = body.get("sessionId") == null
                ? UUID.randomUUID().toString()
                : body.get("sessionId").toString();

        PurchaseEvent e = new PurchaseEvent(
                UUID.randomUUID().toString(),
                sessionId,
                null,
                "buy_Clicked",
                Instant.now().toString(),
                body
        );
        sendEvent(e);
        meterRegistry.counter("buy_click_total").increment();
        Map<String, Object> response = new HashMap<>();
        response.put("sessionId", sessionId);
        return ResponseEntity.ok(response);


    }

    @PostMapping("/confirm")
    public ResponseEntity<?> confirm(@RequestBody Map<String,Object> body) {
        String sessionId = (String) body.get("sessionId");
        PurchaseEvent e = new PurchaseEvent(
                UUID.randomUUID().toString(),
                sessionId,
                (String) body.get("userId"),
                "CONFIRMED",
                Instant.now().toString(),
                body
        );
        sendEvent(e);
        meterRegistry.counter("confirm_total").increment();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/cancel")
    public ResponseEntity<?> cancel(@RequestBody Map<String,Object> body) {
        String sessionId = (String) body.get("sessionId");
        PurchaseEvent e = new PurchaseEvent(
                UUID.randomUUID().toString(),
                sessionId,
                null,
                "CANCELLED",
                Instant.now().toString(),
                body
        );
        sendEvent(e);
        meterRegistry.counter("cancel_total").increment();
        return ResponseEntity.ok().build();
    }


    }


