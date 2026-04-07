package org.example.thuchanh_session03.controller;

import org.example.thuchanh_session03.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public String showEmployees(Model model) {
        List<Employee> employees = List.of(
                new Employee(1, "Nguyen Van A", "IT", 15000.0),
                new Employee(2, "Tran Thi B", "Sales", 8400.0),
                new Employee(3, "Le Van C", "Marketing", 20000.0)
        );

        model.addAttribute("employees", employees);
        return "employee-list";
    }
}

