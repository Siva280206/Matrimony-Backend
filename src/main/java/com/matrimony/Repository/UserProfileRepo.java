package com.matrimony.Repository;

import com.matrimony.Model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import java.util.Optional;

public interface UserProfileRepo extends JpaRepository<UserProfile,Long>,QuerydslPredicateExecutor<UserProfile>  {

    Optional<UserProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
