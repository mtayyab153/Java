package com.example.FGPC_HMS.Service;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Patient;
import com.example.FGPC_HMS.Model.Patient_visit;
import com.example.FGPC_HMS.Model.Sub_Department;
import com.example.FGPC_HMS.Queue.CustomQueue;
import com.example.FGPC_HMS.Queue.Queue_Management;
import com.example.FGPC_HMS.Repositary.Patient_visit_Repo;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class OPD_service {

    @Autowired
    Patient_service patientService;

    @Autowired
    Department_service department_service;

    @Autowired
    Queue_Management queue_management;
    @Autowired
    Patient_visit_Repo patientVisitRepo;

    public HashMap<String, List<String>> get_today_opd_list(){

        HashMap<String, List<String>> OPD = new HashMap<>();

        List<Department> department_list = department_service.find_all_department();

        for (Department dep: department_list){
            OPD.put(dep.getTitle(),new ArrayList<>());
            for (Sub_Department sub_dep: dep.getSub_departments()){
                if(sub_dep.today_opd(LocalDate.now().getDayOfWeek().name())){
                    OPD.get(dep.getTitle()).add(sub_dep.getTitle());
                }
            }
        }
        return OPD;
    }

    public Patient_visit visit_created(Integer mrn, String department,String sub_dep){
        Patient patient1 = patientService.search_patient_by_mrn(mrn);
        if(patient1 != null){
            Patient_visit patient_visit = Patient_visit.builder()
                    .patient(patient1)
                    .department(department)
                    .sub_department(sub_dep)
                    .build();
            return patientVisitRepo.save(patient_visit);
        }
        return null;

    }

    public List<String> create_queue_from_opd_list(){
        HashMap<String, List<String>> list = get_today_opd_list();

        for(Map.Entry<String, List<String>> queueEntry : list.entrySet()){
            for (String value: queueEntry.getValue()){
                queue_management.add_queue(queueEntry.getKey()+"-"+value);
            }
        }
        return queue_management.display_list_queue();
    }

    public List<String> remove_queue(String title){
        queue_management.remove_queue(title);
        return queue_management.display_list_queue();
    }

    public CustomQueue get_queue(String title){
        return queue_management.get_queue(title);
    }

    public Integer no_of_queue_in_list(){
        return queue_management.no_of_queue_in_list();
    }


    public List<String> get_list_queue(){
        return queue_management.display_list_queue();
    }

    public List<Integer> enqueue_token(String title,Integer token){
        queue_management.enqueue(title,token);
        return get_list_of_tokens_in_queue(title);
    }

    public Integer dequeue_token(String title){
        return queue_management.dequeue(title);
    }

    public List<Integer> get_list_of_tokens_in_queue(String title){
        return queue_management.get_element_of_queue(title);
    }


}
