package com.crio.coderhack.service;

import com.crio.coderhack.dto.CreateUserRequest;
import com.crio.coderhack.dto.UpdateScoreRequest;
import com.crio.coderhack.dto.UserResponse;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.repository.UserRepository;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class UserServiceTest {

    @Mock
    private UserRepository repo;
    @InjectMocks
    private UserService serv;

    @BeforeEach
    void setup(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateUser(){
        CreateUserRequest req = new CreateUserRequest("u1", "Alice");
        User user = new User("u1", "Alice", 0 , new HashSet<>());

        when(repo.save(any(User.class))).thenReturn(user);

        UserResponse response = serv.createUser(req);

        assertEquals("u1", response.userId());
        assertEquals("Alice", response.userName());
        assertEquals(0, response.score());
        assertTrue(response.badges().isEmpty());
    }
    
    @Test
    void testUpdateScore() {
        User existing = new User("u1", "John", 0, new HashSet<>());
        when(repo.findById("u1")).thenReturn(Optional.of(existing));
        when(repo.save(any())).thenReturn(existing);

        UpdateScoreRequest req = new UpdateScoreRequest(35);
        UserResponse res = serv.updateScore("u1", req);

        assertTrue(res.badges().contains("CODE_CHAMP"));
        assertEquals(35, res.score());
    }
}
