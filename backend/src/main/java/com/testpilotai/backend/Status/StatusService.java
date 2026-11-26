package com.testpilotai.backend.Status;

import java.util.Map;

import org.springframework.stereotype.Service;

@Service 
public class StatusService {
  public Map<String,String> getStatus(){
        return Map.of("application", "TestPilot AI",
            "status", "RUNNING",
            "version", "0.1.0");
        
    }

    }

