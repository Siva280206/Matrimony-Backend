package com.matrimony.Security.Util;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="jwt")
public record JwtProperties(String secret, long expiration) 
{}
