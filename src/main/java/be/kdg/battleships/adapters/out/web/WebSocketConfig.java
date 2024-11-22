package be.kdg.battleships.adapters.out.web;

import jakarta.websocket.HandshakeResponse;
import jakarta.websocket.server.HandshakeRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
import org.springframework.web.socket.server.support.HttpSessionHandshakeInterceptor;

import java.util.List;
import java.util.Map;

@Configuration
@EnableWebSocketMessageBroker
@Order(Ordered.HIGHEST_PRECEDENCE + 99)
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {


    private Logger logger = LoggerFactory.getLogger(WebSocketConfig.class);

//    @Autowired
//    private JwtDecoder jwtDecoder;
//
//    @Override
//    public void configureClientInboundChannel(ChannelRegistration registration) {
//        registration.interceptors(new ChannelInterceptor() {
//            @Override
//            public Message<?> preSend(Message<?> message, MessageChannel channel) {
//                StompHeaderAccessor accessor =
//                        MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
//                if (StompCommand.CONNECT.equals(accessor.getCommand())) {
//                    List<String> authorization = accessor.getNativeHeader("X-Authorization");
//                    logger.debug("X-Authorization: {}", authorization);
//
//                    String accessToken = authorization.get(0).split(" ")[1];
//                    Jwt jwt = jwtDecoder.decode(accessToken);
//                    var converter = new JwtAuthenticationConverter();
//                    Authentication authentication = converter.convert(jwt);
//                    accessor.setUser(authentication);
//                }
//                return message;
//            }
//        });
//    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/gameSession", "/player");  // Enable message brokers for topics

//        /gameID movemade{Move, playerUuidOfPlayerWhoDidTheMode}
//        /userid gameStarts{gamesessionid, boards, player1Username, player2Username}

        registry.setApplicationDestinationPrefixes("/gameMove");  // Prefix for messages from clients to the server
//        gamesession, playerid, coordinates
//
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")  // Endpoint for WebSocket connection
                .setAllowedOrigins("http://localhost:5173")  // Allow the frontend origin
                .addInterceptors(new OriginHandshakeInterceptor()); // Custom HandshakeInterceptor
    }

    // Custom HandshakeInterceptor to validate the origin explicitly
    private static class OriginHandshakeInterceptor extends HttpSessionHandshakeInterceptor {

        public boolean beforeHandshake(HandshakeRequest request, HandshakeResponse response, WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception {
            String origin = request.getHeaders().get("Origin").get(0);
            // Explicitly check if the origin is allowed
            if ("http://localhost:5173".equals(origin)) {
                return true; // Allow handshake
            }
            return false; // Reject handshake if origin is not allowed
        }
    }


}
