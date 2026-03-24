package br.com.csc.erpsurfcoapi.dto;

import br.com.csc.erpsurfcoapi.entity.BoardEntity;
import br.com.csc.erpsurfcoapi.entity.ProductionStep;

import java.util.List;

// One column in the Kanban board
public record ColumnDTO(
        String step,            // "CUTTING", "SHAPING", etc. — used as column title
        int totalBoards,        // handy for the column header badge
        List<BoardSummaryDTO> boards
) {
    public static ColumnDTO from(ProductionStep step, List<BoardEntity> boards) {
        List<BoardSummaryDTO> summaries = boards.stream()
                .map(BoardSummaryDTO::from)
                .toList();

        return new ColumnDTO(
                step.name(),
                summaries.size(),
                summaries
        );
    }
}