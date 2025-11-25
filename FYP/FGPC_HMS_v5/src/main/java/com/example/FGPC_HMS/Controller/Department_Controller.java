package com.example.FGPC_HMS.Controller;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Service.Department_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/department",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class Department_Controller {

    @Autowired
    Department_service departmentService;


    @PostMapping(value = "/create_department")
    public Department create_department(@RequestBody Department department){
        return departmentService.create_department(department);
    }

    @GetMapping(value = "/find_all_department")
    public List<Department> find_all_department(){
        return departmentService.find_all_department();
    }

    @GetMapping(value = "/find_department_by_title")
    public Department find_department_title(@RequestParam String department_title){
        return departmentService.find_department_title(department_title);
    }

    @GetMapping(value = "/find_department_by_id")
    public Optional<Department> find_department_by_id(@RequestParam Integer department_id){
        return departmentService.find_department_by_id(department_id);
    }

    @PutMapping(value = "/Add_doctor_in_department")
    public String Add_doctor_in_department(@RequestParam Integer doctor_id,@RequestParam Integer department_id){
        return departmentService.Add_doctor_in_department(doctor_id, department_id);
    }
//
    @PutMapping(value = "/Change_doctor_from_one_to_another_department")
    public String Change_doctor_from_one_to_another_department(@RequestParam Integer doctor_id,@RequestParam Integer department_id){
        return departmentService.Change_doctor_from_one_to_another_department(doctor_id, department_id);
    }

    @PutMapping(value = "/Leaving_a_department")
    public String Leaving_a_department(@RequestParam Integer doctor_id){
        return departmentService.Leaving_a_department(doctor_id);
    }

    @PutMapping(value = "/Deleting_Department")
    public String Deleting_Department(@RequestParam Integer department_id){
        return departmentService.Deleting_Department(department_id);
    }




}
