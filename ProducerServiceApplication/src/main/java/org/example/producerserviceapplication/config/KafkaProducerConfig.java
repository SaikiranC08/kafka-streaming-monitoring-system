package org.example.producerserviceapplication.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;





    @Configuration
    public class KafkaProducerConfig {

        @Bean
        // ProducerFactor is spring built in to create producer<k,v>
        public ProducerFactory<String, String> producerFactory() {
            Map<String, Object> props = new HashMap<>();
            //where is our kafka running
            props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");

            //both key and value must convert into (String to bytes ) before sending to kafka ; kafka dont know how to handle the string , json .
            props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
            props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
            // you can add retries, acks, linger.ms etc here for tuning
            //DefaultKafkaProducerFactory using this we are creating the producer according to the our requirement
            return new DefaultKafkaProducerFactory<>(props);
        }

        @Bean
        //again, its spring in built , created so we can use .send(topic,key,value) easily
        public KafkaTemplate<String, String> kafkaTemplate() {
            return new KafkaTemplate<>(producerFactory());
        }
    }


