package com.crio.coderhack.controller;

import com.crio.coderhack.dto.CreateUserRequest;
import com.crio.coderhack.dto.UpdateScoreRequest;
import com.crio.coderhack.dto.UserResponse;
import com.crio.coderhack.service.UserService;
import jakarta.validation.Valid;
import java.security.Provider.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coderhack/api/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid CreateUserRequest createUserRequest){
        return ResponseEntity.ok(userService.createUser(createUserRequest));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String userId){
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponse> updateScore(@PathVariable String userId,
     @RequestBody @Valid UpdateScoreRequest updateScoreRequest){
        return ResponseEntity.ok(userService.updateScore(userId,updateScoreRequest));
     }

     @DeleteMapping("/{userId}")
     public ResponseEntity<Void> delete(@PathVariable String userId){
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
     }
}
