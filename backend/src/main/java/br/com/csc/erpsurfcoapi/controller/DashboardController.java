package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.dto.ColumnDTO;
import br.com.csc.erpsurfcoapi.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    // Only the service — no repository, no BoardEntity anywhere in this class
    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // This is the only endpoint the frontend Kanban calls on load.
    // Returns all columns with their boards in production step order.
    @GetMapping
    public List<ColumnDTO> getDashboard() {
        return dashboardService.getDashboard();
    }
}