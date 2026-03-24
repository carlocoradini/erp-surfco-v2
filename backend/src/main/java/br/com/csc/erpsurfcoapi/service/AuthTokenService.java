package br.com.csc.erpsurfcoapi.service;

import br.com.csc.erpsurfcoapi.entity.AuthTokenEntity;
import br.com.csc.erpsurfcoapi.entity.UserEntity;
import br.com.csc.erpsurfcoapi.repository.AuthTokenRepository;
import br.com.csc.erpsurfcoapi.security.JwtService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthTokenService {

    private final AuthTokenRepository tokenRepository;
    private final JwtService jwtService;

    public AuthTokenService(AuthTokenRepository tokenRepository, JwtService jwtService) {
        this.tokenRepository = tokenRepository;
        this.jwtService = jwtService;
    }

    public String generateToken(UserEntity user){

        String jwt = jwtService.generateToken(user.getUsername());

        AuthTokenEntity token = new AuthTokenEntity();
        token.setToken(jwt);
        token.setUser(user);
        token.setExpiresAt(LocalDateTime.now().plusDays(30));

        tokenRepository.save(token);

        return jwt;
    }

    public boolean isValid(String token){

        return tokenRepository.findByToken(token)
                .filter(t -> !t.isRevoked())
                .filter(t -> t.getExpiresAt().isAfter(LocalDateTime.now()))
                .isPresent();
    }

    public void revokeToken(String token){
        tokenRepository.findByToken(token).ifPresent(t -> {
            t.setRevoked(true);
            tokenRepository.save(t);
        });
    }
}