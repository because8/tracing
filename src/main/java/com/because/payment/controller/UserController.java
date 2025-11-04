package com.because.payment.controller;

import com.because.payment.entity.User;
import com.because.payment.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RequiredArgsConstructor
@RequestMapping("users")
@RestController
public class UserController {
    public final UserService userService;
    @GetMapping
    public Flux<User> getUsers() {
        log.info("getUsers");
        return userService.getUsers();
    }
    @GetMapping("/{id}/")
    public Mono<User> getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }
    @PostMapping
    public Mono<User> addUser(@RequestBody User user) {
        return userService.addUser(user);
    }
    @PatchMapping
    public Mono<User> updateUser(@RequestBody User user) {
        return userService.updateUser(user);
    }
}
