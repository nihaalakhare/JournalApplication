package com.trust.journalapplication.repositories;

import com.trust.journalapplication.entities.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.beans.Transient;
import java.util.List;

@SpringBootTest
public class UserImplRepositoryTests {

    @Autowired
    private UserImplRepository userImplRepository;

    @Test
    @Transient
    public void findUsersForSentimentAnalysis() {
       List<User> user = userImplRepository.findUsersForSentimentAnalysis();
        System.out.println(user);
    }
}
