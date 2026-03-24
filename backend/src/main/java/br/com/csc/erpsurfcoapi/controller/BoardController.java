package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.dto.BoardSummaryDTO;
import br.com.csc.erpsurfcoapi.service.BoardService;
import br.com.csc.erpsurfcoapi.service.BoardService.CreateBoardRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    // FIX: removed @Autowired — constructor injection is enough.
    // Having both @Autowired on the field AND a constructor is redundant
    // and confusing. Spring will use the constructor automatically.
    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping
    public List<BoardSummaryDTO> getBoards() {
        return boardService.getAllBoards();
    }

    @GetMapping("/{id}")
    public BoardSummaryDTO getBoard(@PathVariable Long id) {
        return boardService.getBoardById(id);
    }

    // FIX: was accepting BoardEntity directly — now accepts CreateBoardRequest.
    // Returns 201 Created instead of 200 OK, which is the correct HTTP status
    // for a resource creation.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BoardSummaryDTO createBoard(@RequestBody CreateBoardRequest request) {
        return boardService.createBoard(request);
    }

    // FIX: changed from @PostMapping to @PatchMapping — advancing a step is
    // a partial update, not a creation. PATCH is semantically correct here.
    @PatchMapping("/{id}/advance")
    public BoardSummaryDTO advanceBoard(
            @PathVariable Long id,
            Authentication authentication
    ) {
        String username = authentication.getName();
        return boardService.advanceBoard(id, username);
    }
}