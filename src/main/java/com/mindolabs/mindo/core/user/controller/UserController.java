package com.mindolabs.mindo.core.user.controller;

import com.mindolabs.mindo.core.common.security.annotation.HasAuthority;
import com.mindolabs.mindo.core.common.security.constant.Authority;
import com.mindolabs.mindo.core.user.dto.CreateUserDTO;
import com.mindolabs.mindo.core.user.dto.UserDataDTO;
import com.mindolabs.mindo.core.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping()
    @HasAuthority(Authority.USER_READ)
    public List<UserDataDTO> getAllUsers() {
        return this.userService.getAllUsers();
    }

    @PostMapping()
    @HasAuthority(Authority.USER_CREATE)
    @ResponseStatus(HttpStatus.CREATED)
    public UserDataDTO createUser(@RequestBody @Valid CreateUserDTO body) {
        return this.userService.addUser(body);
    }

    @GetMapping("/{id}")
    @HasAuthority(Authority.USER_READ)
    public UserDataDTO findUserById(@PathVariable String id) {
        return this.userService.getUserById(id);
    }

    @DeleteMapping("/{id}")
    @HasAuthority(Authority.USER_DELETE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void deleteUserById(@PathVariable String id) {
        this.userService.deleteUserById(id);
    }
}
