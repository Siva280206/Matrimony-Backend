package com.matrimony.Security.Util;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.matrimony.Security.UserPrincipal;

@Component
public class SecurityUtil {
   public Long getUserId(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated() 
            || authentication instanceof AnonymousAuthenticationToken) {
            throw new IllegalArgumentException("User is not authenticated");
        }
          if (!(authentication.getPrincipal() instanceof UserPrincipal userPrincipal)) {
            throw new IllegalArgumentException("Invalid authentication principal");
        }

        return userPrincipal.getId();
    }
}
