package com.matrimony.Model;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@Table(name="messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id; 

    @ManyToOne
    @JoinColumn(name="connection_id",nullable=false)
    private ConnectionRequest connection;

    @ManyToOne
    @JoinColumn(name="sender_id",nullable=false)
    private User sender;

    @Column(name="content",columnDefinition="TEXT")
    private String content;

    @CreatedDate
    @Column(name="sent_at",nullable=false,updatable=false)
    private LocalDateTime sentAt;

}
