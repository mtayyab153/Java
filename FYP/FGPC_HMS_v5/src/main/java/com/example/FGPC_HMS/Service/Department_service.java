package com.example.FGPC_HMS.Service;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Doctor;
import com.example.FGPC_HMS.Model.Sub_Department;
import com.example.FGPC_HMS.Repositary.Department_Repo;
import com.example.FGPC_HMS.Repositary.Doctor_Repo;
import com.example.FGPC_HMS.Repositary.Sub_department_Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Department_service {

    @Autowired
    Department_Repo department_repo;

    @Autowired
    Doctor_service doctorService;

    @Autowired
    Sub_department_Repo sub_department_repo;

    public Department create_department(Department department){
        Optional<Department> department1 = Optional.ofNullable(find_department_title(department.getTitle()));
        if(department1.isPresent()){
            return department1.get();
        }
        return department_repo.save(department);
    }

    public Optional<Department> find_department_by_id(Integer department_id){
        return department_repo.findById(department_id);
    }

    public Department find_department_title(String title){
        return department_repo.findByTitle(title);
    }

    public List<Department> find_all_department(){
        return department_repo.findAll();
    }

    public String Add_doctor_in_department(Integer doctor_id,Integer deparment_id){
        Optional<Doctor> doctor = doctorService.Find_doctor_id(doctor_id);
        if(doctor.isPresent()){
            if(doctor.get().getDepartment() == null){
                Optional<Department> department = this.find_department_by_id(deparment_id);
                if(department.isPresent()){
                    doctor.get().setDepartment(department.get());
                    department.get().getDoctors().add(doctor.get());
                    department_repo.save(department.get());
                    return "Doctor id -> "+doctor.get().getDoctor_id()+" is added to department id -> "+department.get().getDepartment_id();
                }else {
                    return "Department not found";
                }
            }else {
                return "Doctor is already in department";
            }

        }else {
            return "doctor not found";
        }
    }


    public String Change_doctor_from_one_to_another_department(Integer doctor_id,Integer deparment_id){
        Optional<Doctor> doctor = doctorService.Find_doctor_id(doctor_id);
        if(doctor.isPresent()){
                Optional<Department> department = this.find_department_by_id(deparment_id);
                if(department.isPresent()){
                    doctor.get().setDepartment(department.get());
                    department.get().getDoctors().add(doctor.get());
                    department_repo.save(department.get());
                    return "Doctor id -> "+doctor.get().getDoctor_id()+" is added to department id -> "+department.get().getDepartment_id();
                }else {
                    return "Department not found";
                }
        }else {
            return "doctor not found";
        }
    }

    public String Leaving_a_department(Integer doctor_id){
        Optional<Doctor> doctor = doctorService.Find_doctor_id(doctor_id);
        if(doctor.isPresent()){
            if(doctor.get().getDepartment() != null){
                Optional<Department> department = this.find_department_by_id(doctor.get().getDepartment().getDepartment_id());
                if(department.isPresent()){
                    if (doctor.get().getSubDepartment() != null){
                        return "the doctor is in some sub department";
                    }
                    doctor.get().setDepartment(null);
                    department.get().getDoctors().remove(doctor.get());
                    department_repo.save(department.get());
                    return "Doctor id -> "+doctor.get().getDoctor_id()+" is removed from department id -> "+department.get().getDepartment_id();
                }else {
                    return "Department not found";
                }
            }else {
                return "Doctor is not in any department";
            }

        }else {
            return "doctor not found";
        }
    }

    public String Deleting_Department(Integer department_id){
        Optional<Department> department = department_repo.findById(department_id);
        if (department.isPresent()){
            if(department.get().getSub_departments().stream().count() == 0){
                if(department.get().getDoctors().stream().count() == 0){
                    department_repo.delete(department.get());
                    return "Department Deleted";
                }else {
                    return "Department contains Doctors";
                }
            }else {
                return "Department contains Sub department";
            }
        }else {
            return "Department not found";
        }
    }

}
