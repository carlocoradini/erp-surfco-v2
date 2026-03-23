package br.com.csc.erpsurfcoapi.controller;

import br.com.csc.erpsurfcoapi.entity.WorkLogEntity;
import br.com.csc.erpsurfcoapi.service.WorkLogService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/worklogs")
public class WorkLogController {

    private final WorkLogService workLogService;

    public WorkLogController(WorkLogService workLogService){
        this.workLogService = workLogService;
    }

    @GetMapping
    public List<WorkLogEntity> getAll(){
        return workLogService.getAllLogs();
    }
}