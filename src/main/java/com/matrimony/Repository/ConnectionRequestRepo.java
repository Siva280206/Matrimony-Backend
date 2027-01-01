package com.matrimony.Repository;
import com.matrimony.Model.ConnectionRequest;
import com.matrimony.Model.User;
import com.matrimony.Model.Enum.ConnectionRequestStatus;

import java.util.Optional;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ConnectionRequestRepo extends JpaRepository<ConnectionRequest,Long>{

    Optional<ConnectionRequest> findBySenderAndReceiverAndStatus(
        User sender,
        User receiver,
        ConnectionRequestStatus status
    );
    List<ConnectionRequest> findByReceiverAndStatus(
        User receiver,
        ConnectionRequestStatus status
    );
    List<ConnectionRequest> findBySenderAndStatus(
        User sender,
        ConnectionRequestStatus status
    );
    boolean existsBySenderAndReceiverAndStatus(
    User sender,
    User receiver,
    ConnectionRequestStatus status
);
boolean existsBySenderIdAndReceiverIdAndStatus(
    Long senderId,
    Long receiverId,
    ConnectionRequestStatus status
);

}
