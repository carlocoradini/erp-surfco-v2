package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.entity.UserEntity;
import br.com.csc.erpsurfcoapi.security.JwtService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public String login(@RequestBody UserEntity user){
        return jwtService.generateToken(user.getUsername());
    }
}