package com.matrimony.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.matrimony.Model.User;
import com.matrimony.Model.Enum.ActivityStatus;
import com.matrimony.Model.Enum.Gender;
import com.matrimony.Model.Enum.RegistrationStatus;

public interface UserRepo extends JpaRepository<User,Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByStatus(RegistrationStatus status);

    List<User> findByActivity(ActivityStatus activity);

    List<User> findByGenderAndActivityAndStatus(
            Gender gender,
            ActivityStatus activity,
            RegistrationStatus status);
}
