package com.eyerov.equipmenttracker;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final EquipmentWebSocketHandler handler;
    private final WebSocketAuthHandshakeInterceptor authInterceptor;

    public WebSocketConfig(
            EquipmentWebSocketHandler handler,
            WebSocketAuthHandshakeInterceptor authInterceptor) {
        this.handler = handler;
        this.authInterceptor = authInterceptor;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(handler, "/ws/equipment")
                .addInterceptors(authInterceptor);
    }
}