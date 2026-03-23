package br.com.csc.erpsurfcoapi.service;

import br.com.csc.erpsurfcoapi.entity.WorkLogEntity;
import br.com.csc.erpsurfcoapi.repository.WorkLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkLogService {

    private final WorkLogRepository workLogRepository;

    public WorkLogService(WorkLogRepository workLogRepository){
        this.workLogRepository = workLogRepository;
    }

    public List<WorkLogEntity> getAllLogs(){
        return workLogRepository.findAll();
    }

    public WorkLogEntity createLog(WorkLogEntity log){
        return workLogRepository.save(log);
    }
}