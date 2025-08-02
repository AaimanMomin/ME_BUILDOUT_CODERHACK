package com.crio.coderhack.service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import com.crio.coderhack.dto.CreateUserRequest;
import com.crio.coderhack.dto.UpdateScoreRequest;
import com.crio.coderhack.dto.UserResponse;
import com.crio.coderhack.entity.User;
import com.crio.coderhack.exception.UserNotFoundException;
import com.crio.coderhack.repository.UserRepository;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserResponse createUser(@Valid CreateUserRequest createUserRequest) {
        User user = User.builder()
        .userId(createUserRequest.userId())
        .userName(createUserRequest.userName())
        .score(0)
        .badges(new HashSet<>())
        .build();
        userRepository.save(user);
        return toDto(user);
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
        .stream().sorted(Comparator.comparingInt(User::getScore))
        .map(this::toDto).toList();
    }

    public UserResponse getUserById(String userId) {
        return toDto(userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException(userId)));
    }

    public UserResponse updateScore(String userId, @Valid UpdateScoreRequest updateScoreRequest) {
        User user = userRepository.findById(userId).orElseThrow(()-> new UserNotFoundException(userId));
        user.setScore(updateScoreRequest.score());
        updateBadges(user);
        userRepository.save(user);
        return toDto(user);
    }

    public void deleteUser(String userId) {
        if(!userRepository.existsById(userId)) throw new UserNotFoundException(userId);
        userRepository.deleteById(userId);
    }

    private void updateBadges(User user) {
        Set<String> newBadges = new HashSet<>();

        int score = user.getScore();
        if(score >= 1) newBadges.add("CODE_NINJA");
        if(score >= 30) newBadges.add("CODE_CHAMP");
        if(score >= 60) newBadges.add("CODE_MASTER");

        user.setBadges(newBadges);    
    }

    private UserResponse toDto(User user){
        return new UserResponse(user.getUserId(), user.getUserName(), user.getScore(), user.getBadges());
    }
    
}
