package com.example.FGPC_HMS.Service;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Doctor;
import com.example.FGPC_HMS.Repositary.Doctor_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.Optional;

@Service
public class Doctor_service {

    @Autowired
    Doctor_Repo doctor_repo;

    public Doctor Create_Doctor_profile(Doctor doctor){
        return doctor_repo.save(doctor);
    }

    public Optional<Doctor> Find_doctor_id(Integer doctor_id){
        return doctor_repo.findById(doctor_id);
    }


    public String Update_Doctor(Doctor doctor){
        Optional<Doctor> doctor1 = doctor_repo.findById(doctor.getDoctor_id());
        if (doctor1.isPresent()){
          doctor.setDepartment(doctor1.get().getDepartment());
          doctor.setSubDepartment(doctor1.get().getSubDepartment());
          doctor_repo.save(doctor);
            return "Doctor Profile updated";
        }else {
            return "Doctor not found";
        }

    }


}
