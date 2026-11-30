package org.example.gameflix;

import org.example.gameflix.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GameFlixApplicationTest {
    @Autowired
    private UserService userService;

    @Test
    void getAllUsers_ShouldReturnList() {
        var users = userService.getAllUsers();
        System.out.println(users.getFirst().getUsername());
        Assertions.assertFalse(users.isEmpty());
    }
    @Test
    void getUserById_ShouldReturnUser(){
        var user = userService.getUserByEmail("FakeEmail@University.edu");
        System.out.println(user.getUsername());
        Assertions.assertTrue(user.getUsername().equals("UnitTestUser"));
    }
}


