package com.faang.employees.service;

import com.faang.employees.model.FaangEmployee;
import com.faang.employees.repo.FaangEmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FaangEmpService {
    @Autowired
    FaangEmpRepo faangEmpRepo;

    public FaangEmpService() {

    }

    public FaangEmployee create(FaangEmployee faangEmp) {
        return faangEmpRepo.save(faangEmp);
    }

    public Optional<FaangEmployee> getFaangEmp(String id) {
        return faangEmpRepo.findById(id);
    }

    public List<FaangEmployee> getAll() {
        return faangEmpRepo.findAll();
    }
}
