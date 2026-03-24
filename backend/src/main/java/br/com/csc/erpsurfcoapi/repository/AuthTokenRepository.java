package br.com.csc.erpsurfcoapi.repository;

import br.com.csc.erpsurfcoapi.entity.AuthTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthTokenRepository extends JpaRepository<AuthTokenEntity, Long> {

    Optional<AuthTokenEntity> findByToken(String token);
}