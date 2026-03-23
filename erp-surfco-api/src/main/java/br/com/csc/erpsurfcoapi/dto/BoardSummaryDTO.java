package br.com.csc.erpsurfcoapi.dto;

import br.com.csc.erpsurfcoapi.entity.BoardEntity;
import java.time.LocalDateTime;

// Java record: immutable, no boilerplate, perfect for DTOs.
// Fields are final, constructor is generated, equals/hashCode/toString included.
public record BoardSummaryDTO(
        Long id,
        String model,
        String specifications,
        String currentStep,
        String clientName,      // flattened — frontend doesn't need the whole Client object

        LocalDateTime createdAt
) {
    // Static factory: mapping lives here, not in the service.
    // The service calls BoardSummaryDTO.from(board) and doesn't know the internals.
    public static BoardSummaryDTO from(BoardEntity board) {
        return new BoardSummaryDTO(
                board.getId(),
                board.getModel(),
                board.getSpecifications(),
                board.getCurrentStep().name(),
                board.getClient().getName(),
                board.getCreatedAt()
        );
    }
}