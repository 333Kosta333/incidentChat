package com.example.chat.security;

import java.util.Set;
import java.util.UUID;

public interface SecurityService {
    CurrentUser getCurrentUser();

    class CurrentUser {
        private UUID id;
        private Set<String> roles;

        public CurrentUser(UUID id, Set<String> roles) {
            this.id = id;
            this.roles = roles;
        }
        public UUID getId() { return id; }
        public Set<String> getRoles() { return roles; }
        public boolean hasRole(String r) { return roles != null && roles.contains(r); }
    }
}