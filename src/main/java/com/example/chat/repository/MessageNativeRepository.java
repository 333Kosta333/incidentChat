package com.example.chat.repository;

import com.example.chat.controller.dto.RoomMessageDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Repository
public class MessageNativeRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    public List<RoomMessageDto> findRoomMessagesWithGlobalPos(UUID creatorId, boolean isSupport, UUID roomId, int limit, int offset) {
        String sql = "WITH user_rooms AS (" +
                "  SELECT r.id FROM room r WHERE r.creator_id = :creatorId OR (:isSupport = true AND r.status = 'SUPPORT')" +
                "), user_msgs AS (" +
                "  SELECT m.id, m.room_id, m.sender_id, m.content, m.created_at, row_number() OVER (ORDER BY m.created_at, m.id) as global_pos" +
                "  FROM message m WHERE m.room_id IN (SELECT id FROM user_rooms)" +
                ") SELECT um.id, um.room_id, um.sender_id, um.content, um.created_at, um.global_pos" +
                " FROM user_msgs um WHERE um.room_id = :roomId ORDER BY um.created_at DESC, um.id DESC LIMIT :limit OFFSET :offset";

        Query q = em.createNativeQuery(sql);
        q.setParameter("creatorId", creatorId);
        q.setParameter("isSupport", isSupport);
        q.setParameter("roomId", roomId);
        q.setParameter("limit", limit);
        q.setParameter("offset", offset);

        @SuppressWarnings("unchecked")
        List<Object[]> rows = q.getResultList();
        List<RoomMessageDto> result = new ArrayList<>();
        for (Object[] r : rows) {
            RoomMessageDto dto = new RoomMessageDto();
            dto.setId(r[0] == null ? null : UUID.fromString(r[0].toString()));
            dto.setRoomId(r[1] == null ? null : UUID.fromString(r[1].toString()));
            dto.setSenderId(r[2] == null ? null : UUID.fromString(r[2].toString()));
            dto.setContent(r[3] == null ? null : r[3].toString());
            dto.setCreatedAt(r[4] == null ? null : OffsetDateTime.parse(r[4].toString()));
            dto.setGlobalPosition(r[5] == null ? null : Long.valueOf(r[5].toString()));
            result.add(dto);
        }
        return result;
    }

    @Transactional(readOnly = true)
    public long countUserRoomsMessages(UUID creatorId, boolean isSupport) {
        String sql = "SELECT count(1) FROM message m WHERE m.room_id IN (SELECT r.id FROM room r WHERE r.creator_id = :creatorId OR (:isSupport = true AND r.status = 'SUPPORT'))";
        Query q = em.createNativeQuery(sql);
        q.setParameter("creatorId", creatorId);
        q.setParameter("isSupport", isSupport);
        Object single = q.getSingleResult();
        if (single instanceof Number) {
            return ((Number) single).longValue();
        }
        return Long.parseLong(single.toString());
    }
}