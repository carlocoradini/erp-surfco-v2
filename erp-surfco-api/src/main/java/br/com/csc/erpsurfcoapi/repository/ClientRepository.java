package br.com.csc.erpsurfcoapi.repository;

import br.com.csc.erpsurfcoapi.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, Long> {

    // Spring Data generates the query from the method name — no @Query needed
    Optional<ClientEntity> findByNameIgnoreCase(String name);

    Optional<ClientEntity> findByName(String s);
}
