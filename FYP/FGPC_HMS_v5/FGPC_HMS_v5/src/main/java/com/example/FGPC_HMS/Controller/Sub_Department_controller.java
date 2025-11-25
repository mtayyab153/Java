package com.example.FGPC_HMS.Controller;


import com.example.FGPC_HMS.Model.Sub_Department;
import com.example.FGPC_HMS.Service.OPD_service;
import com.example.FGPC_HMS.Service.Sub_Department_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping(value = "/sub_department",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class Sub_Department_controller {

    @Autowired
    Sub_Department_service sub_department_service;


    @PostMapping(value = "/create_sub_department")
    public String create_sub_department(@RequestBody Sub_Department subDepartment,@RequestParam Integer department_id,@RequestParam Integer doctor_id){
        return sub_department_service.create_sub_Department(subDepartment,department_id,doctor_id);
    }



    @PutMapping(value = "/change_the_sub_department_inCharge")
    public String change_the_sub_department_inCharge(@RequestParam Integer sub_department_id,@RequestParam Integer doctor_id){
        return sub_department_service.change_the_sub_department_inCharge(sub_department_id,doctor_id);
    }

    @DeleteMapping(value = "/deleting_sub_department")
    public String deleting_sub_department(@RequestParam Integer sub_department_id){
        return sub_department_service.deleting_sub_department(sub_department_id);
    }





}
