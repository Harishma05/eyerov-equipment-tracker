package com.eyerov.equipmenttracker;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class EquipmentWebSocketHandler extends TextWebSocketHandler {
    private final EquipmentEvents events;
    public EquipmentWebSocketHandler(EquipmentEvents events) { this.events = events; }
    @Override public void afterConnectionEstablished(WebSocketSession session) { events.add(session); }
    @Override public void afterConnectionClosed(WebSocketSession session, CloseStatus status) { events.remove(session); }
}
