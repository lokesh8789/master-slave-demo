package com.master.service;

import com.master.aspect.ReadOnly;
import com.master.entity.User;
import com.master.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final R2dbcEntityTemplate r2dbcEntityTemplate;

    public Mono<User> createUser(User user) {
        user.setId(UUID.randomUUID().toString());
        return userRepository.save(user);
//        return r2dbcEntityTemplate.insert(user);
    }

    @ReadOnly
    @Transactional(readOnly = true)
    public Flux<User> getAllUser() {
        return userRepository.findAll();
    }
}
