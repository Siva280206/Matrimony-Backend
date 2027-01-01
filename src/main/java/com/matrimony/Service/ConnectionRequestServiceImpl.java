package com.matrimony.Service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.matrimony.Model.ConnectionRequest;
import com.matrimony.Model.User;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.ConnectionRequestStatus;
import com.matrimony.Model.Enum.RegistrationStatus;
import com.matrimony.Repository.ConnectionRequestRepo;
import com.matrimony.Repository.UserRepo;
import com.matrimony.Security.UserPrincipal;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConnectionRequestServiceImpl
        implements ConnectionRequestService {

    private final ConnectionRequestRepo connectionRequestRepo;
    private final UserRepo userRepo;

    // Get currently authenticated user
    private User getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();//Using stored value in JwtAuthenticationFilter

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                !(authentication.getPrincipal() instanceof UserPrincipal principal)) {

            throw new IllegalStateException("User is not authenticated");
        }

        return userRepo.findById(principal.getId())
                .orElseThrow(() ->
                        new IllegalStateException("Authenticated user not found"));
    }

    // Validate user eligibility
    private void validateEligibleUser(User user) {

        if (user.getStatus() != RegistrationStatus.APPROVED ||
                user.getActivity() != ActivityStatus.ACTIVE) {

            throw new IllegalStateException(
                    "Only approved and active users can participate in connections");
        }
    }

    // Send connection request
    @Override
    @Transactional
    public ConnectionRequest sendRequest(Long receiverId) {

        User sender = getCurrentUser();

        User receiver = userRepo.findById(receiverId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Receiver not found"));

        validateEligibleUser(sender);
        validateEligibleUser(receiver);

        if (sender.getId().equals(receiver.getId())) {
            throw new IllegalArgumentException(
                    "You cannot send a connection request to yourself");
        }

        if (sender.getGender() == receiver.getGender()) {
            throw new IllegalArgumentException(
                    "Connection requests can only be sent to opposite gender users");
        }

        // Check existing request in the same direction
        if (connectionRequestRepo
                .findBySenderAndReceiverAndStatus(
                        sender, receiver, ConnectionRequestStatus.PENDING)
                .isPresent()) {

            throw new IllegalStateException(
                    "A pending request already exists");
        }

        // Check whether they are already connected
        if (connectionRequestRepo
                .findBySenderAndReceiverAndStatus(
                        sender, receiver, ConnectionRequestStatus.ACCEPTED)
                .isPresent()
                ||
                connectionRequestRepo
                .findBySenderAndReceiverAndStatus(
                        receiver, sender, ConnectionRequestStatus.ACCEPTED)
                .isPresent()) {

            throw new IllegalStateException(
                    "You are already connected with this user");
        }

        // Check whether receiver has already requested sender
        if (connectionRequestRepo
                .findBySenderAndReceiverAndStatus(
                        receiver, sender, ConnectionRequestStatus.PENDING)
                .isPresent()) {

            throw new IllegalStateException(
                    "This user has already sent you a request. Please respond to it.");
        }

        ConnectionRequest request = new ConnectionRequest();

        request.setSender(sender);
        request.setReceiver(receiver);
        request.setStatus(ConnectionRequestStatus.PENDING);

        return connectionRequestRepo.save(request);
    }

    // Accept connection request
    @Override
    @Transactional
    public ConnectionRequest acceptRequest(Long senderId) {

        User receiver = getCurrentUser();

        User sender = userRepo.findById(senderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Sender not found"));

        if (receiver.getId().equals(sender.getId())) {
            throw new IllegalArgumentException(
                    "You cannot accept your own request");
        }

        validateEligibleUser(sender);
        validateEligibleUser(receiver);

        ConnectionRequest request = connectionRequestRepo
                .findBySenderAndReceiverAndStatus(
                        sender, receiver, ConnectionRequestStatus.PENDING)
                .orElseThrow(() ->
                        new IllegalStateException("Pending request not found"));

        request.setStatus(ConnectionRequestStatus.ACCEPTED);

        return connectionRequestRepo.save(request);
    }

    // Reject connection request
    @Override
    @Transactional
    public ConnectionRequest rejectRequest(Long senderId) {

        User receiver = getCurrentUser();

        User sender = userRepo.findById(senderId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Sender not found"));

        if (receiver.getId().equals(sender.getId())) {
            throw new IllegalArgumentException(
                    "You cannot reject your own request");
        }

        validateEligibleUser(receiver);

        ConnectionRequest request = connectionRequestRepo
                .findBySenderAndReceiverAndStatus(
                        sender, receiver, ConnectionRequestStatus.PENDING)
                .orElseThrow(() ->
                        new IllegalStateException("Pending request not found"));

        request.setStatus(ConnectionRequestStatus.REJECTED);

        return connectionRequestRepo.save(request);
    }
}