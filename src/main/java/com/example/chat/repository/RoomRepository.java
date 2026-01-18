package com.example.chat.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public interface RoomRepository extends Repository<Object, UUID> {

    interface RoomProjection {
        UUID getId();
        UUID getCreatorId();
        String getStatus();
    }

    @Query(value = "SELECT r.id as id, r.creator_id as creator_id, r.status as status FROM room r WHERE r.incident_id = :incidentId", nativeQuery = true)
    Optional<RoomProjection> findByIncidentId(@Param("incidentId") String incidentId);
}