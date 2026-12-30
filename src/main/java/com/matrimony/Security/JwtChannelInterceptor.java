package com.matrimony.Security;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtChannelInterceptor implements ChannelInterceptor {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel messageChannel){
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
        if(accessor!=null && StompCommand.CONNECT.equals(accessor.getCommand())){
            String authorizationHeader = accessor.getFirstNativeHeader("Authorization");
            if(authorizationHeader==null || !authorizationHeader.startsWith("Bearer ")){
                throw new BadCredentialsException(
                    "Missing JWT in STOMP CONNECT frame"
                );
            }
              String token = authorizationHeader.substring(7);

            String email = jwtService.extractEmail(token);
            String accountType = jwtService.extractAccountType(token);
            if (email == null || accountType == null) {
                throw new BadCredentialsException("Invalid JWT token claims");
            }

            UserPrincipal principal =
                    (UserPrincipal) userDetailsService
                            .loadUserByUsername(accountType + ":" + email);

            if (!jwtService.isTokenValid(token, principal)) {

                throw new BadCredentialsException(
                    "Invalid JWT token"
                );
            }

            Authentication authentication =
                    new UsernamePasswordAuthenticationToken(
                            principal,
                            null,
                            principal.getAuthorities()
                    );

            accessor.setUser(authentication);
        }

        return message;
    }
}
