package br.com.csc.erpsurfcoapi.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class WorkLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private UserEntity user;

    @ManyToOne
    private BoardEntity board;

    @Enumerated(EnumType.STRING)
    private ProductionStep step;

    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

    private String notes;

    public WorkLogEntity(){}

    public WorkLogEntity(UserEntity user, BoardEntity board, ProductionStep step) {
        this.board = board;
        this.user = user;
        this.step = step;
        this.startedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public BoardEntity getBoard() {
        return board;
    }

    public void setBoard(BoardEntity board) {
        this.board = board;
    }

    public ProductionStep getStep() {
        return step;
    }

    public void setStep(ProductionStep step) {
        this.step = step;
    }

    public LocalDateTime getStartedAt() { return  startedAt;  }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = LocalDateTime.now();
    }

    public LocalDateTime getFinishedAt() { return finishedAt; }

    public void setFinishedAt() {
        this.finishedAt = LocalDateTime.now();
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
