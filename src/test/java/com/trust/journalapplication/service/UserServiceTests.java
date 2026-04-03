package com.trust.journalapplication.service;

import com.trust.journalapplication.services.UserService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled
public class UserServiceTests {

    @Autowired
    private UserService userService;

    @Test
    public void UserServiceTests() {
        assertEquals(4, 6-2);
        assertNotNull(userService.findUserByUsername("Nihal"));
    }

}
