# Incident Chat API

Endpoint: `GET /api/incidents/{incidentId}/room/messages?limit={limit}&offset={offset}`

- Authorization: Bearer token (Spring Security) — endpoint uses current authenticated user.
- Access rules: only the creator of the room can access messages. If the room has status `SUPPORT`, users with `SUPPORT` role can also access.

Response JSON:

```json
{
  "messages": [
    {
      "id": "uuid",
      "roomId": "uuid",
      "senderId": "uuid",
      "content": "string",
      "createdAt": "2026-01-18T12:34:56Z",
      "globalPosition": 125
    }
  ],
  "totalInUserRooms": 1024,
  "limit": 50,
  "offset": 0
}
```

Fields:
- messages: list of messages for the room (paginated by limit+offset)
- globalPosition: position of the message relative to all messages across rooms for the user (1-based)
- totalInUserRooms: total number of messages across rooms that belong to the user (or visible to them as support)

Notes:
- Implementation uses PostgreSQL CTE + window function to compute `globalPosition`. For large datasets consider per-user monotonic sequence or materialized index for performance.