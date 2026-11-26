package com.testpilotai.backend.Status;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class StatusController {
    private final StatusService statusService;
    public StatusController(StatusService statusService){
        this.statusService = statusService;
    }

    @GetMapping("/api/v1/status")
    public Map<String,String> getStatus(){
        return statusService.getStatus();
       
        
    }
    
}
