package br.com.csc.erpsurfcoapi.service;

import br.com.csc.erpsurfcoapi.dto.BoardSummaryDTO;
import br.com.csc.erpsurfcoapi.entity.BoardEntity;
import br.com.csc.erpsurfcoapi.entity.ClientEntity;
import br.com.csc.erpsurfcoapi.repository.BoardRepository;
import br.com.csc.erpsurfcoapi.repository.ClientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BoardService {

    // FIX: prefer constructor injection over @Autowired on the field.
    // @Autowired on a field makes the class harder to test and hides dependencies.
    private final BoardRepository boardRepository;
    private final ClientRepository clientRepository;

    public BoardService(BoardRepository boardRepository, ClientRepository clientRepository) {
        this.boardRepository = boardRepository;
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    public List<BoardSummaryDTO> getAllBoards() {
        return boardRepository.findAllWithClient()
                .stream()
                .map(BoardSummaryDTO::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public BoardSummaryDTO getBoardById(Long id) {
        BoardEntity board = boardRepository.findByIdWithClient(id)
                .orElseThrow(() -> new EntityNotFoundException("Board not found: " + id));
        return BoardSummaryDTO.from(board);
    }

    @Transactional
    public BoardSummaryDTO createBoard(CreateBoardRequest request) {

        // Find existing client by name, or create a new one on the fly.
        // This means "João Silva" typed twice won't create two separate clients.
        ClientEntity client = clientRepository.findByName(request.clientName())
                .orElseGet(() -> {
                    ClientEntity newClient = new ClientEntity();
                    newClient.setName(request.clientName());
                    return clientRepository.save(newClient);
                });

        BoardEntity board = new BoardEntity(
                request.model(),
                request.specifications(),
                request.documentPath(),
                null,
                null,
                client
        );

        return BoardSummaryDTO.from(boardRepository.save(board));
    }

    @Transactional
    public BoardSummaryDTO advanceBoard(Long id, String username) {
        // Load with client so the returned DTO can include client name
        BoardEntity board = boardRepository.findByIdWithClient(id)
                .orElseThrow(() -> new EntityNotFoundException("Board not found: " + id));

        board.advanceStep();
        // Note: no explicit save() needed — the entity is managed within
        // the transaction, changes are flushed automatically on commit.

        return BoardSummaryDTO.from(board);
    }

    // Simple request record — lives in the service file or a dto/ subfolder
    public record CreateBoardRequest(
            String model,
            String specifications,
            String documentPath,
            @NotBlank String clientName
    ) {}
}