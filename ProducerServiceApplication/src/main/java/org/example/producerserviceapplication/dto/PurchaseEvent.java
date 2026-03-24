package org.example.producerserviceapplication.dto;



import lombok.Data;

import java.util.Map;

@Data
public class PurchaseEvent {

        private String eventId;
        private String sessionId;
        private String userId;
        private String type;
        private String timestamp;
        private Map<String,Object> metadata;

        public PurchaseEvent() {}

        public PurchaseEvent(String eventId, String sessionId, String userId, String type, String timestamp, Map<String,Object> metadata) {
                this.eventId = eventId;
                this.sessionId = sessionId;
                this.userId = userId;
                this.type = type;
                this.timestamp = timestamp;
                this.metadata = metadata;
        }
}
