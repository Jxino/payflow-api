package com.jxino.payflowapi.controller;

import com.jxino.payflowapi.domain.ProjectSummary;
import com.jxino.payflowapi.service.PayflowApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payflow-api")
public class PayflowApiController {
    private final PayflowApiService service;

    public PayflowApiController(PayflowApiService service) {
        this.service = service;
    }

    @GetMapping
    public ProjectSummary summary() {
        return service.getSummary();
    }
}
