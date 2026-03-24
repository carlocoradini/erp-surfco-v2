package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.security.JwtService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/dev")
public class DevController {

    private final JwtService jwtService;

    public DevController(JwtService jwtService){
        this.jwtService = jwtService;
    }

    @GetMapping("/token/{username}")
    public Map<String, String> generate(@PathVariable String username){

        String token = jwtService.generateToken(username);

        return Map.of(
                "token", token,
                "link", "http://localhost:5173/?token=" + token
        );
    }
}