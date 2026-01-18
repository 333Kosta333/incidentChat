package com.example.chat.service;

import com.example.chat.controller.dto.RoomMessageDto;
import com.example.chat.controller.dto.RoomMessagesResponse;
import com.example.chat.repository.MessageNativeRepository;
import com.example.chat.repository.RoomRepository;
import com.example.chat.security.SecurityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class IncidentChatService {

    private final MessageNativeRepository messageRepo;
    private final RoomRepository roomRepository;
    private final SecurityService securityService;

    public IncidentChatService(MessageNativeRepository messageRepo, RoomRepository roomRepository, SecurityService securityService) {
        this.messageRepo = messageRepo;
        this.roomRepository = roomRepository;
        this.securityService = securityService;
    }

    @Transactional(readOnly = true)
    public RoomMessagesResponse getRoomMessagesByIncident(String incidentId, int limit, int offset) {
        var currentUser = securityService.getCurrentUser();
        var roomOpt = roomRepository.findByIncidentId(incidentId);
        if (roomOpt.isEmpty()) {
            throw new IllegalArgumentException("Room for incident not found");
        }
        var room = roomOpt.get();
        UUID creatorId = room.getCreatorId();
        String status = room.getStatus();

        boolean allowed = creatorId.equals(currentUser.getId()) || ("SUPPORT".equalsIgnoreCase(status) && currentUser.hasRole("SUPPORT"));
        if (!allowed) {
            throw new SecurityException("No access to this room");
        }
        boolean isSupport = currentUser.hasRole("SUPPORT");

        List<RoomMessageDto> messages = messageRepo.findRoomMessagesWithGlobalPos(creatorId, isSupport, room.getId(), limit, offset);
        long total = messageRepo.countUserRoomsMessages(creatorId, isSupport);

        return new RoomMessagesResponse(messages, total, limit, offset);
    }
}