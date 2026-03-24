package br.com.csc.erpsurfcoapi.repository;

import br.com.csc.erpsurfcoapi.entity.WorkLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkLogRepository extends JpaRepository<WorkLogEntity, UUID> {
}
