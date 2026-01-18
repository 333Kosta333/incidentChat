package com.example.chat.controller.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public class RoomMessageDto {
    private UUID id;
    private UUID roomId;
    private UUID senderId;
    private String content;
    private OffsetDateTime createdAt;
    private Long globalPosition;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getRoomId() { return roomId; }
    public void setRoomId(UUID roomId) { this.roomId = roomId; }
    public UUID getSenderId() { return senderId; }
    public void setSenderId(UUID senderId) { this.senderId = senderId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }
    public Long getGlobalPosition() { return globalPosition; }
    public void setGlobalPosition(Long globalPosition) { this.globalPosition = globalPosition; }
}