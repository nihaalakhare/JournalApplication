package com.trust.journalapplication.service;

import com.trust.journalapplication.services.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @Test
    public void testSendEmail() {
        emailService.sendEmail("dayscholar01@gmail.com",
                "Testing java mail",
                "Hello");
    }
}
