package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.entity.UserEntity;
import br.com.csc.erpsurfcoapi.repository.UserRepository;
import br.com.csc.erpsurfcoapi.service.AuthTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    @Autowired
    private final AuthTokenService tokenService;

    @Autowired
    private final UserRepository userRepository;

    public TokenController(AuthTokenService tokenService, UserRepository userRepository) {
        this.tokenService = tokenService;
        this.userRepository = userRepository;
    }

    @PostMapping("/{username}")
    public Map<String, String> generate(@PathVariable String username) {

        UserEntity user = userRepository
                .findByUsername(username)
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity();
                    newUser.setUsername(username);
                    return userRepository.save(newUser);
                });

        String token = tokenService.generateToken(user);

        return Map.of("token", token);
    }
}