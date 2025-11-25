package com.example.FGPC_HMS.Service;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Doctor;
import com.example.FGPC_HMS.Model.Sub_Department;
import com.example.FGPC_HMS.Repositary.Department_Repo;
import com.example.FGPC_HMS.Repositary.Doctor_Repo;
import com.example.FGPC_HMS.Repositary.Sub_department_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class Sub_Department_service {

    @Autowired
    Department_service  departmentService;

    @Autowired
    Department_Repo department_repo;

    @Autowired
    Doctor_Repo doctor_repo;

    @Autowired
    Doctor_service doctorService;

    @Autowired
    Sub_department_Repo sub_department_repo;

    public String create_sub_Department(Sub_Department subDepartment,Integer department_id,Integer doctor_id){
        Optional<Department> department = departmentService.find_department_by_id(department_id);
        if(department.isPresent()){
            Optional<Doctor> doctor = doctorService.Find_doctor_id(doctor_id);
            if (doctor.isPresent()){
                if(doctor.get().getDepartment() != null){
                    if (doctor.get().getDepartment().getDepartment_id() == department.get().getDepartment_id()){
                        if (doctor.get().getSubDepartment() == null){
                            subDepartment.setDepartment(department.get());
                            department.get().getSub_departments().add(subDepartment);
                            subDepartment.setInCharge_id(doctor.get());
                            doctor.get().setSubDepartment(subDepartment);
                            sub_department_repo.save(subDepartment);
                            department_repo.save(department.get());
                            return "Sub Department is created";
                        }else {
                            return "doctor is already in another sub-department";
                        }
                    }else {
                        return "Doctor is not in that Department";
                    }
                }else {
                    return "Doctor is not in any Department";
                }
            }else {
                return "Doctor not found";
            }
        }else {
            return "Department not found";
        }

    }

    public String change_the_sub_department_inCharge(Integer Sub_department_id,Integer doctor_id){
        Optional<Sub_Department> subDepartment = sub_department_repo.findById(Sub_department_id);
        if(subDepartment.isPresent()){
            Optional<Doctor> doctor = doctorService.Find_doctor_id(doctor_id);
            if (doctor.isPresent()){
                if (doctor.get().getDepartment().getDepartment_id() == subDepartment.get().getDepartment().getDepartment_id()){
                    if (doctor.get().getSubDepartment() == null){
                        doctor.get().setSubDepartment(subDepartment.get());
                        subDepartment.get().setInCharge_id(doctor.get());
                        doctor_repo.save(doctor.get());
                        sub_department_repo.save(subDepartment.get());
                        return "Sub-department="+subDepartment.get().getSub_department_id()+" inCharge is change to doctor="+doctor.get().getDoctor_id();
                    } else if (doctor.get().getSubDepartment().getSub_department_id() == subDepartment.get().getSub_department_id()) {
                        return "doctor is already in the selected department";
                    } else {
                        return "doctor is another sub department";
                    }
                }else {
                    return "The selected doctor is not in that department";
                }
            }else {
                return "Doctor not found";
            }
        }else {
            return "Sub Department not found";
        }
    }


    public String deleting_sub_department(Integer sub_departmemt_id){
        Optional<Sub_Department> subDepartment = sub_department_repo.findById(sub_departmemt_id);
        if (subDepartment.isPresent()){
            Optional<Department> department = department_repo.findById(subDepartment.get().getDepartment().getDepartment_id());
            if(department.isPresent()){
                department.get().getSub_departments().remove(subDepartment.get());
                subDepartment.get().setInCharge_id(null);
                department_repo.save(department.get());
                sub_department_repo.delete(subDepartment.get());
                return "Sub department deleted";
            }else {
                return "the Parent department not found";
            }
        }else {
            return "Sub department not found";
        }

    }

}
