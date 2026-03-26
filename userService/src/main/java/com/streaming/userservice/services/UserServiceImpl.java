package com.streaming.userservice.services;

import com.streaming.userservice.clients.VideoServiceClient;
import com.streaming.userservice.dto.UserDTO;
import com.streaming.userservice.entities.User;
import com.streaming.userservice.mappers.UserMapper;
import com.streaming.userservice.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final VideoServiceClient videoServiceClient;

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = userMapper.fromDTO(userDTO);
        return userMapper.toDTO(userRepository.save(user));
    }

    @Override
    public UserDTO getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.toDTO(user);
    }

    @Override
    public void addToWatchlist(Long userId, Long videoId) {

        if (!videoServiceClient.checkVideoExists(videoId)) {
            throw new RuntimeException("Video ID " + videoId + " does not exist!");
        }

        User user = userRepository.findById(userId).orElseThrow();
        user.getWatchlist().add(videoId);
        userRepository.save(user);
    }

    @Override
    public void addToHistory(Long userId, Long videoId) {
        User user = userRepository.findById(userId).orElseThrow();
        user.getHistory().add(videoId);
        userRepository.save(user);
    }
    @Override
    public UserDTO login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password!");
        }

        return userMapper.toDTO(user);
    }
}