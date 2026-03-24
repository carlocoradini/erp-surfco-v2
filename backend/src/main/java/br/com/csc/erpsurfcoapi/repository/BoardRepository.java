package br.com.csc.erpsurfcoapi.repository;

import br.com.csc.erpsurfcoapi.entity.BoardEntity;
import br.com.csc.erpsurfcoapi.entity.ProductionStep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BoardRepository extends JpaRepository<BoardEntity, Long> {

    // FIX: JOIN FETCH forces the client to be loaded in the same SQL query.
    // Without this, accessing board.getClient() triggers a separate SELECT
    // for every board in the list — that's N+1.
    @Query("SELECT b FROM BoardEntity b JOIN FETCH b.client ORDER BY b.createdAt DESC")
    List<BoardEntity> findAllWithClient();

    // Useful for the dashboard grouping — one query per step, or use the above
    // and group in Java (preferred for small datasets)
    @Query("SELECT b FROM BoardEntity b JOIN FETCH b.client WHERE b.currentStep = :step")
    List<BoardEntity> findByStepWithClient(ProductionStep step);

    // For the board detail view
    @Query("SELECT b FROM BoardEntity b JOIN FETCH b.client WHERE b.id = :id")
    Optional<BoardEntity> findByIdWithClient(Long id);
}