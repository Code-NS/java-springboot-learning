package com.nikita.securityapp;

import com.nikita.securityapp.entities.User;
import com.nikita.securityapp.entities.enums.Role;
import com.nikita.securityapp.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class SecurityAppApplicationTests {

    @Autowired
    private JwtService jwtService;

    @Test
    void contextLoadsAndGeneratesValidJwtToken() {
        User user = User.builder()
                .id(1L)
                .email("nikita@gmail.com")
                .password("1234")
                .name("Nikita")
                .roles(Set.of(Role.USER, Role.ADMIN))
                .build();

        String token = jwtService.generateAccessToken(user);
        assertNotNull(token);

        Long userId = jwtService.getUserIdFromToken(token);
        assertEquals(user.getId(), userId);
    }
}
