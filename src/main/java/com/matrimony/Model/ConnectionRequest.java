package com.matrimony.Model;
import jakarta.persistence.*;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.matrimony.Model.Enum.ConnectionRequestStatus;

import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.CreatedDate;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name="connection_requests")
public class ConnectionRequest{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    @JoinColumn(name="sender_id",nullable=false) //Foregin key creation
    private User sender;

    @ManyToOne
    @JoinColumn(name="receiver_id",nullable=false)
    private User receiver;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false)
    private ConnectionRequestStatus status;

    @CreatedDate
    @Column(nullable=false, updatable=false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable=false)
    private LocalDateTime updatedAt;

}