package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.entity.UserEntity;
import br.com.csc.erpsurfcoapi.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public List<UserEntity> getAll(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserEntity getById(@PathVariable UUID id){
        return userService.getUserById(id);
    }

    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
        return userService.createUser(user);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id){
        userService.deleteUser(id);
    }
}