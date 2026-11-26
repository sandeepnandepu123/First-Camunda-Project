package org.camunda.bpm.spring.boot.example.simple.controller;

import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
@RestController
@RequestMapping
public class studentDiscount {
    private final RuntimeService runtimeService;

    public studentDiscount(RuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    public String startDiscount(@RequestParam String studentName, @RequestParam double gpa) {
        Map<String, Object> variable = new HashMap<>();

        variable.put("studentName ", studentName);
        variable.put("gpa", gpa);

        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey("studentDiscount", variable);
        return "student discount process started " + processInstance.getId();
    }
}
