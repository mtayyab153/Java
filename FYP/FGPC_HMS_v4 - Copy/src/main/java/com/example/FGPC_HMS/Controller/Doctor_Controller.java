package com.example.FGPC_HMS.Controller;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Doctor;
import com.example.FGPC_HMS.Service.Doctor_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(value = "/doctor",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class Doctor_Controller {

    @Autowired
    Doctor_service doctorService;


    @PostMapping(value = "/create_doctor")
    public Doctor create_doctor(@RequestBody Doctor doctor){
        return doctorService.Create_Doctor_profile(doctor);
    }

    @PutMapping(value = "/update_doctor")
    public String update_doctor(@RequestBody Doctor doctor){
        return doctorService.Update_Doctor(doctor);
    }

    @GetMapping(value = "/find_doctor_by_id")
    public Optional<Doctor> create_department(@RequestParam Integer doctor_id){
        return doctorService.Find_doctor_id(doctor_id);
    }

}
