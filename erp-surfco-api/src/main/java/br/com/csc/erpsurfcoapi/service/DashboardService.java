package br.com.csc.erpsurfcoapi.service;

import br.com.csc.erpsurfcoapi.dto.ColumnDTO;
import br.com.csc.erpsurfcoapi.entity.BoardEntity;
import br.com.csc.erpsurfcoapi.entity.ProductionStep;
import br.com.csc.erpsurfcoapi.repository.BoardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final BoardRepository boardRepository;

    public DashboardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    @Transactional(readOnly = true)
    public List<ColumnDTO> getDashboard() {

        // Single query — loads all boards with their clients in one SQL JOIN
        List<BoardEntity> allBoards = boardRepository.findAllWithClient();

        // Group boards by their current step
        Map<ProductionStep, List<BoardEntity>> grouped = allBoards.stream()
                .collect(Collectors.groupingBy(BoardEntity::getCurrentStep));

        // Build one ColumnDTO per step, preserving enum order.
        // Steps with zero boards still appear as empty columns — the frontend
        // needs every column to render the full Kanban, even if empty.
        return Arrays.stream(ProductionStep.values())
                .map(step -> ColumnDTO.from(step, grouped.getOrDefault(step, List.of())))
                .toList();
    }
}