package com.because.payment.service;

import com.because.payment.entity.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserService {
    Flux<User> getUsers();

    Mono<User> addUser(User user);

    Mono<User> getUser(Long id);

    Mono<User> updateUser(User user);
}
