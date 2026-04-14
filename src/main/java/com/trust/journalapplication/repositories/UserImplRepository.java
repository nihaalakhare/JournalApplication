package com.trust.journalapplication.repositories;

import com.trust.journalapplication.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserImplRepository extends JpaRepository<User, String> {

    @Query(value = "SELECT * FROM users WHERE email IS NOT NULL " +
            "AND email REGEXP '^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$' " +
            "AND sentiment_analysis = 1", nativeQuery = true)
    List<User> findUsersForSentimentAnalysis();
}
