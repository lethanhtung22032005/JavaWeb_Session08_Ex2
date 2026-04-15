package com.session08ex2.service;

import com.session08ex2.model.dto.EmployeeDto;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    public void save(EmployeeDto dto) {
        System.out.println("Saved: " + dto.getEmail());
    }
}