package com.faang.employees.controller;

import com.faang.employees.model.FaangEmployee;
import com.faang.employees.service.FaangEmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "api/employees")
public class FaangEmpController {
    private FaangEmpService faangEmpService;

    @Autowired
    public FaangEmpController(FaangEmpService faangEmpService) {
        this.faangEmpService = faangEmpService;
    }

    // POST /api/employees
    @PostMapping
    public ResponseEntity<FaangEmployee> createFaangEmp(@RequestBody FaangEmployee employee) {
        FaangEmployee saved = faangEmpService.create(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/employees
    @GetMapping
    public List<FaangEmployee> getAllFaangEmp() {
        return faangEmpService.getAll();
    }
}
