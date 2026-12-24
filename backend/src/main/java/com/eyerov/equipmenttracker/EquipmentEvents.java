package com.eyerov.equipmenttracker;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import tools.jackson.databind.ObjectMapper;

@Component
public class EquipmentEvents {

    private final Set<WebSocketSession> sessions = ConcurrentHashMap.newKeySet();
    private final ObjectMapper mapper;

    public EquipmentEvents(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public void add(WebSocketSession session) {
        sessions.add(session);
    }

    public void remove(WebSocketSession session) {
        sessions.remove(session);
    }

    public void broadcast(String action, Equipment item) {
        try {
            String message = mapper.writeValueAsString(new Event(action, item));

            for (WebSocketSession session : sessions) {
                try {
                    if (session.isOpen()) {
                        session.sendMessage(new TextMessage(message));
                    }
                } catch (Exception exception) {
                    sessions.remove(session);
                }
            }
        } catch (Exception exception) {
            throw new IllegalStateException(
                    "Could not publish equipment update", exception);
        }
    }

    public record Event(String action, Equipment equipment) {}
}