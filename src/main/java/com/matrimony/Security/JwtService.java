package com.matrimony.Security;

import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

    private final Key signingKey;
    private final long expirationMillis;

    public JwtService(
        @Value("${jwt.secret}")String secret,
        @Value("${jwt.expiration}")long expirationMillis){
            byte[] keyBytes = Decoders.BASE64.decode(secret);
            this.signingKey = Keys.hmacShaKeyFor(keyBytes);
            this.expirationMillis = expirationMillis;
    }

    public String generateToken(UserPrincipal principal) {

        Date now = new Date();
        Date expiration = new Date(
                now.getTime() + expirationMillis);

        String role = principal.getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        return Jwts.builder()
                .subject(principal.getEmail())
                .claim("id", principal.getId())
                .claim("accountType", principal.getAccountType())
                .claim("role", role)
                .issuedAt(now)
                .expiration(expiration)
                .signWith(signingKey)
                .compact();
    }

    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    public String extractAccountType(String token) {
        return extractAllClaims(token).get("accountType", String.class);
    }

    public Long extractAccountId(String token) {
        return extractAllClaims(token).get("id", Long.class);
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    public boolean isTokenValid(
            String token,
            UserPrincipal principal) {

        Claims claims = extractAllClaims(token);

        String tokenEmail = claims.getSubject();
        String tokenAccountType =
                claims.get("accountType", String.class);
        Long tokenId = claims.get("id", Long.class);

        return tokenEmail.equalsIgnoreCase(principal.getEmail())
                && tokenAccountType.equals(principal.getAccountType())
                && tokenId.equals(principal.getId())
                && claims.getExpiration().after(new Date());
    }

    private Claims extractAllClaims(String token) {

        return Jwts.parser()
                .verifyWith((javax.crypto.SecretKey) signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}