package com.matrimony.Security;

import java.util.List;
import java.util.Locale;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.matrimony.Model.Admin;
import com.matrimony.Model.User;
import com.matrimony.Model.Enum.AccountType;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.RegistrationStatus;
import com.matrimony.Repository.AdminRepo;
import com.matrimony.Repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepo userRepo;
    private final AdminRepo adminRepo;


    @Override
    public UserDetails loadUserByUsername(String loginId)
            throws UsernameNotFoundException {

        if (loginId == null || !loginId.contains(":")) {
            throw new UsernameNotFoundException("Invalid login identifier");
        }

        String[] parts = loginId.split(":", 2);

        AccountType accountType;
        try {
            accountType = AccountType.valueOf(parts[0].toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new UsernameNotFoundException("Invalid account type");
        }

        String email = parts[1].trim().toLowerCase(Locale.ROOT);

        if (email.isBlank()) {
            throw new UsernameNotFoundException("Email is required");
        }

        if (accountType == AccountType.USER) {
            return loadUser(email);
        }

        if (accountType == AccountType.ADMIN) {
            return loadAdmin(email);
        }

        throw new UsernameNotFoundException("Invalid account type");
    }

    private UserDetails loadUser(String email) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        if (user.getStatus() != RegistrationStatus.APPROVED) {
            throw new UsernameNotFoundException(
                    "Your account is not approved");
        }

        if (user.getActivity() != ActivityStatus.ACTIVE) {
            throw new UsernameNotFoundException(
                    "Your account is not active");
        }

        return new UserPrincipal(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                "USER",
                List.of(new SimpleGrantedAuthority("ROLE_USER"))
        );
    }

    private UserDetails loadAdmin(String email) {

        Admin admin = adminRepo.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Admin not found"));

        return new UserPrincipal(
                admin.getId(),
                admin.getEmail(),
                admin.getPassword(),
                "ADMIN",
                List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
        );
    }
}