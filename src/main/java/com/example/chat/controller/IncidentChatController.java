package com.example.chat.controller;

import com.example.chat.controller.dto.RoomMessagesResponse;
import com.example.chat.service.IncidentChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/incidents")
public class IncidentChatController {

    private final IncidentChatService chatService;

    public IncidentChatController(IncidentChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/{incidentId}/room/messages")
    public ResponseEntity<RoomMessagesResponse> getRoomMessages(
            @PathVariable String incidentId,
            @RequestParam(defaultValue = "50") int limit,
            @RequestParam(defaultValue = "0") int offset
    ) {
        var resp = chatService.getRoomMessagesByIncident(incidentId, limit, offset);
        return ResponseEntity.ok(resp);
    }
}