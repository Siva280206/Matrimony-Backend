package com.matrimony.Security;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            CustomUserDetailsService userDetailsService) {

        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Read the Authorization header
        String authHeader = request.getHeader("Authorization");

        // 2. If there is no Bearer token, continue without authentication
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. Extract the JWT (remove "Bearer ")
        String token = authHeader.substring(7);

        try {
            // 4. Extract identity information from the JWT
            String email = jwtService.extractEmail(token);
            String accountType = jwtService.extractAccountType(token);

            // 5. Load the account only if this request is not already authenticated
            if (email != null
                    && SecurityContextHolder.getContext().getAuthentication() == null) {

                String loginId = accountType + ":" + email;

                UserDetails userDetails =
                        userDetailsService.loadUserByUsername(loginId);

                // 6. Validate token against the current database account
                if (jwtService.isTokenValid(token, (UserPrincipal) userDetails)) {

                    // 7. Create Spring Security Authentication
                    Authentication authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );

                    // 8. Store authentication for this request
                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);
                }
            }

        } catch (JwtException | IllegalArgumentException | AuthenticationException ex) {

            // Invalid, expired, or unrecognized account: do not authenticate
            SecurityContextHolder.clearContext();
        }

        // 9. Continue the remaining filter chain
        filterChain.doFilter(request, response);
    }
}