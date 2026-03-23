package br.com.csc.erpsurfcoapi.dto;

import br.com.csc.erpsurfcoapi.entity.WorkLogEntity;
import java.time.LocalDateTime;

public record WorkLogDTO(
        Long id,
        Long boardId,
        String boardModel,          // flattened — frontend needs the name, not the object
        String employeeUsername,    // same: just the name, no UserEntity exposed
        String step,                // which step was being worked on
        LocalDateTime startedAt,
        LocalDateTime finishedAt,
        String notes
) {
    public static WorkLogDTO from(WorkLogEntity w) {
        return new WorkLogDTO(
                w.getId(),
                w.getBoard().getId(),
                w.getBoard().getModel(),
                w.getUser().getUsername(),  // adjust getter to match your UserEntity
                w.getStep().name(),         // adjust if field is named differently
                w.getStartedAt(),
                w.getFinishedAt(),
                w.getNotes()
        );
    }
}