package com.example.chat.controller.dto;

import java.util.List;

public class RoomMessagesResponse {
    private List<RoomMessageDto> messages;
    private long totalInUserRooms;
    private int limit;
    private int offset;

    public RoomMessagesResponse() {}

    public RoomMessagesResponse(List<RoomMessageDto> messages, long totalInUserRooms, int limit, int offset) {
        this.messages = messages;
        this.totalInUserRooms = totalInUserRooms;
        this.limit = limit;
        this.offset = offset;
    }

    public List<RoomMessageDto> getMessages() { return messages; }
    public void setMessages(List<RoomMessageDto> messages) { this.messages = messages; }
    public long getTotalInUserRooms() { return totalInUserRooms; }
    public void setTotalInUserRooms(long totalInUserRooms) { this.totalInUserRooms = totalInUserRooms; }
    public int getLimit() { return limit; }
    public void setLimit(int limit) { this.limit = limit; }
    public int getOffset() { return offset; }
    public void setOffset(int offset) { this.offset = offset; }
}