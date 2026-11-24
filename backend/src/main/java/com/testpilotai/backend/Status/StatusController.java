package com.testpilotai.backend.Status;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class StatusController {

    @GetMapping("/api/v1/status")
    public Map<String,String> getStatus(){
        return Map.of("application", "TestPilot AI",
            "status", "RUNNING",
            "version", "0.1.0");
        
    }
    
}
