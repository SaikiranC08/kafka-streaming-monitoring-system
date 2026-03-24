package org.example.ConsumerServiceApplication.dto;

import lombok.Data;

import java.util.Map;

@Data
public class MessageDto {
    private String eventId;
    private String sessionId;
    private String userId;
    private String type;
    private String timestamp;
    private Map<String,Object> metadata;

    public MessageDto() {}

    public MessageDto(String eventId, String sessionId, String userId, String type, String timestamp, Map<String,Object> metadata) {
        this.eventId = eventId;
        this.sessionId = sessionId;
        this.userId = userId;
        this.type = type;
        this.timestamp = timestamp;
        this.metadata = metadata;
    }
}
