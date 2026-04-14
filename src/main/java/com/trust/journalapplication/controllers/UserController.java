package com.trust.journalapplication.controllers;

import com.trust.journalapplication.apiResponse.QuotesReponse;
import com.trust.journalapplication.apiResponse.WeatherResponse;
import com.trust.journalapplication.entities.JournalEntry;
import com.trust.journalapplication.entities.User;
import com.trust.journalapplication.services.QuoteService;
import com.trust.journalapplication.services.RedisService;
import com.trust.journalapplication.services.UserService;
import com.trust.journalapplication.services.WeatherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/user")
@Tag(name = "User Access", description = "CRUD")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private QuoteService quoteService;

    @GetMapping("/getuser")
    @Operation(summary = "Get User By ID")
    public ResponseEntity<User> getUserById() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Optional<User> user = Optional.ofNullable(userService.findUserByUsername(username));
        if (user.isPresent()) {
            return new ResponseEntity<>(user.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @DeleteMapping
    @Operation(summary = "Delete User")
    public ResponseEntity<?> deleteUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        userService.deleteByUsername(username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @PutMapping("/update-user")
    @Operation(summary = "Update User")
    public ResponseEntity<?> updateUser(@RequestBody User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User userInDB = userService.findUserByUsername(username);

        if (userInDB != null) {
            if (user.getUsername() != null && !user.getUsername().isEmpty()) {
                userInDB.setUsername(user.getUsername());
            }
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                userInDB.setPassword(passwordEncoder.encode(user.getPassword()));
            }
            if (user.getRoles() != null && !user.getRoles().isEmpty()) {
                userInDB.setRoles(user.getRoles());
            }
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                userInDB.setEmail(user.getEmail());
            }
            if (user.getSentimentAnalysis() != null) {
                userInDB.setSentimentAnalysis(user.getSentimentAnalysis());
            }

            userService.save(userInDB);
            return new ResponseEntity<>(userInDB, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }


    @GetMapping("/greetings")
    @Operation(summary = "Greeting to the User")
    public ResponseEntity<?> greetings(@RequestParam String city) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username =  authentication.getName();
        WeatherResponse weatherResponse = weatherService.getWeatherForCity(city);
        QuotesReponse quotesReponse = quoteService.getQuote();
        String greetings = "", thought = "";
        if (weatherResponse != null) {
            greetings = ", Weather feels like " + weatherResponse.getCurrent().getFeelslike() +"°C";
            thought = "Thought of the day: " + quotesReponse.getQuote();
        }
        return new ResponseEntity<>("Hello "+ username + greetings +"   "
                + thought , HttpStatus.OK);
    }

}
