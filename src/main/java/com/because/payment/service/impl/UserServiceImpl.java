package com.because.payment.service.impl;

import com.because.payment.entity.User;
import com.because.payment.repository.UserRepository;
import com.because.payment.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    @Override
    public Flux<User> getUsers() {
        return userRepository.findAll();
    }

    @Override
    public Mono<User> addUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Mono<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Mono<User> updateUser(User user) {
        return userRepository.save(user);
    }
}
