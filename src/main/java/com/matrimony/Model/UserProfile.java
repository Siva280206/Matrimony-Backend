package com.matrimony.Model;

import com.matrimony.Model.Enum.Diet;
import com.matrimony.Model.Enum.EducationLevel;
import com.matrimony.Model.Enum.MaritalStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
@Table(name = "user_profiles", indexes = {
        @Index(name = "idx_religion_language", columnList = "religion, motherTongue"),
        @Index(name = "idx_location", columnList = "country, state, city"),
        @Index(name = "idx_education_income", columnList = "educationLevel, annualIncome")
})
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Physical & Lifestyle
    private Double heightInCm;

    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    @Enumerated(EnumType.STRING)
    private Diet diet;

    // Cultural & Language
    private String religion;
    private String motherTongue;

    // Location
    private String country;
    private String state;
    private String city;

    // Education & Career
    @Enumerated(EnumType.STRING)
    private EducationLevel educationLevel;

    private String occupation;
    private Long annualIncome;

    // Bio & Photo Privacy (Ready for Feature 2)
    @Column(length = 1000)
    private String bio;

    private String profilePictureUrl;

    @Column(nullable = false)
    private boolean photosPrivate = false;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
