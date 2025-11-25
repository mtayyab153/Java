package com.example.FGPC_HMS.Service;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Doctor;
import com.example.FGPC_HMS.Model.Patient;
import com.example.FGPC_HMS.Model.Visit;
import com.example.FGPC_HMS.Repositary.Department_Repo;
import com.example.FGPC_HMS.Repositary.Doctor_Repo;
import com.example.FGPC_HMS.Repositary.Patient_repositary;
import com.example.FGPC_HMS.Repositary.Visit_Repo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class Visit_Service {

    Integer tokenNumber = 1;
    private final Visit_Repo visitRepository;
    private final Patient_repositary patientRepository;
    private final Doctor_Repo doctorRepository;
    private final Department_Repo departmentRepository;


    public Visit_Service(Visit_Repo visitRepository, Patient_repositary patientRepository,
                        Doctor_Repo doctorRepository, Department_Repo departmentRepository) {
        this.visitRepository = visitRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    public Visit createVisit(Integer patientId, Integer doctorId, Integer departmentId) {
        Patient patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(() -> new EntityNotFoundException("Doctor not found"));
        Department department = departmentRepository.findById(departmentId).orElseThrow(() -> new EntityNotFoundException("Department not found"));

        Visit visit = new Visit();
        visit.setPatient(patient);
        visit.setDoctor(doctor);
        visit.setDepartment(department);
        visit.setDate(LocalDate.now());
        visit.setToken(tokenNumber);

        tokenNumber++;

        visitRepository.save(visit);

        return visit;
    }

    public Visit getVisitById(Long visitId) {
        return visitRepository.findById(visitId).orElseThrow(() -> new EntityNotFoundException("Visit not found"));
    }

    public List<Visit> getLastTenVisits(Integer patientId) {
        return visitRepository.findTop10ByPatientMrnOrderByDateDesc(patientId);
    }


}
