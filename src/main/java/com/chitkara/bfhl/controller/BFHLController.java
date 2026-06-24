package com.chitkara.bfhl.controller;

import com.chitkara.bfhl.dto.RequestDTO;
import com.chitkara.bfhl.dto.ResponseDTO;
import com.chitkara.bfhl.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    @GetMapping("/health")
    public Map<String, String> health() {

        return Map.of("status", "UP");

    }

    @PostMapping("/bfhl")
    public ResponseDTO process(@RequestBody RequestDTO request) {

        return bfhlService.process(request);

    }
}