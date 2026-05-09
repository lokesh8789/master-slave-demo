package com.master.service;

import com.master.aspect.ReadOnly;
import com.master.entity.User;
import com.master.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user) {
        user.setId(UUID.randomUUID().toString());
        return userRepository.save(user);
    }

    @ReadOnly
    @Transactional
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
