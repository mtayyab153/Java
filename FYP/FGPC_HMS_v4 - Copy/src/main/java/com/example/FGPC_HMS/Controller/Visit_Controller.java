package com.example.FGPC_HMS.Controller;

import com.example.FGPC_HMS.Model.Department;
import com.example.FGPC_HMS.Model.Doctor;
import com.example.FGPC_HMS.Model.Patient;
import com.example.FGPC_HMS.Model.Visit;
import com.example.FGPC_HMS.Repositary.*;
import com.example.FGPC_HMS.Service.Visit_Service;
import com.example.FGPC_HMS.Service.Visit_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@RestController
@RequestMapping("/visits")
public class Visit_Controller {


    private final Visit_Service visitService;
    private final Patient_repositary patient_repositary;
    private final Family_repositary family_repositary;

    public Visit_Controller(Visit_Service visitService, Patient_repositary patient_repositary, Family_repositary family_repositary) {
        this.visitService = visitService;
        this.patient_repositary = patient_repositary;
        this.family_repositary = family_repositary;
    }

    //create a visit and get last 10 visits.
    @PostMapping("/new")
    public Map<String, Object> createVisit(@RequestParam Integer patientId, @RequestParam Integer doctorId,
                                           @RequestParam Integer departmentId) {
        Visit visit = visitService.createVisit(patientId, doctorId, departmentId);

        String name = visit.getPatient().getName();
        String dep =  visit.getDepartment().getTitle();
        String doc = visit.getDoctor().getName();
        String dat = visit.getDate().toString();
        String vid = visit.getId().toString();
        String tokenId = visit.getToken().toString();
        String pid = visit.getPatient().getMrn().toString();
        String fid = String.valueOf(visit.getPatient().getFamily().getFamily_id());
        String address = visit.getPatient().getAddress();
        String gender = visit.getPatient().getGender().toString();
        LocalDate bd = visit.getPatient().getDate_of_birth().toLocalDate();
        long year = ChronoUnit.YEARS.between(bd,LocalDate.now());
        String age = String.valueOf(year);

        Map<String, Object> response = new HashMap<>();
        response.put("tokenNumber", tokenId);
        response.put("patientMrn", pid);
        response.put("familyId", fid);
        response.put("visitId", vid);
        response.put("patientName", name);
        response.put("department", dep);
        response.put("doctor", doc);
        response.put("date", dat);
        response.put("address", address);
        response.put("age", age);
        response.put("gender", gender);

        List<Visit> lastTenVisits = visitService.getLastTenVisits(patientId);
        List<Map<String, Object>> lastTenVisitsData = new ArrayList<>();
        for (Visit v : lastTenVisits) {
            Map<String, Object> visitData = new HashMap<>();
            visitData.put("visitId", v.getId());
            visitData.put("doctorName", v.getDoctor().getName());
            visitData.put("departmentTitle", v.getDepartment().getTitle());
            visitData.put("date", v.getDate().toString());
            lastTenVisitsData.add(visitData);
        }
        response.put("lastTenVisits", lastTenVisitsData);

        return response;
    }



    //get visit by visit id
    @GetMapping("/{visitId}")
    public Map<String, Object>  getVisitById(@PathVariable Long visitId) {

        Visit visit = visitService.getVisitById(visitId);

        String name = visit.getPatient().getName();
        Integer patientId = visit.getPatient().getMrn();
        String dep =  visit.getDepartment().getTitle();
        String doc = visit.getDoctor().getName();
        String dat = visit.getDate().toString();
        String vid = visit.getId().toString();
        String tokenId = visit.getToken().toString();
        String pid = visit.getPatient().getMrn().toString();
        String fid = String.valueOf(visit.getPatient().getFamily().getFamily_id());
        String address = visit.getPatient().getAddress();
        String gender = visit.getPatient().getGender().toString();
        LocalDate bd = visit.getPatient().getDate_of_birth().toLocalDate();
        long year = ChronoUnit.YEARS.between(bd,LocalDate.now());
        String age = String.valueOf(year);

        Map<String, Object> response = new HashMap<>();
        response.put("tokenNumber", tokenId);
        response.put("patientMrn", pid);
        response.put("familyId", fid);
        response.put("visitId", vid);
        response.put("patientName", name);
        response.put("department", dep);
        response.put("doctor", doc);
        response.put("date", dat);
        response.put("address", address);
        response.put("age", age);
        response.put("gender", gender);

        List<Visit> lastTenVisits = visitService.getLastTenVisits(patientId);
        List<Map<String, Object>> lastTenVisitsData = new ArrayList<>();
        for (Visit v : lastTenVisits) {
            Map<String, Object> visitData = new HashMap<>();
            visitData.put("visitId", v.getId());
            visitData.put("doctorName", v.getDoctor().getName());
            visitData.put("departmentTitle", v.getDepartment().getTitle());
            visitData.put("date", v.getDate().toString());
            lastTenVisitsData.add(visitData);
        }
        response.put("lastTenVisits", lastTenVisitsData);

        return response;

    }

    //get last 10 visits by patient id
    @GetMapping("/findByPatientId")
    public List<Map<String, Object>> getLastTenVisits(Integer patientId) {
        List<Visit> visits = visitService.getLastTenVisits(patientId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Visit visit : visits) {
            Map<String, Object> visitData = new HashMap<>();
            visitData.put("visitId", visit.getId());
            visitData.put("doctorName", visit.getDoctor().getName());
            visitData.put("departmentTitle", visit.getDepartment().getTitle());
            visitData.put("date", visit.getDate().toString());
            result.add(visitData);
        }

        return result;
    }

    //get patient info plus last 10 visits by patient id
    @GetMapping("/findByPatientIdInfo")
    public List<String> getVisitByPatient(@RequestParam Integer patientId) {

        List<Visit> lastTenVisits = visitService.getLastTenVisits(patientId);
        List<String> response = new ArrayList<>();

        // Add patient information to the response
        Patient patient = lastTenVisits.get(0).getPatient();
        response.add("Patient Name: " + patient.getName());
        response.add("Patient MRN: " + patient.getMrn().toString());
        response.add("Family ID: " + patient.getFamily().getFamily_id());
        response.add("Address: " + patient.getAddress());
        response.add("Gender: " + patient.getGender().toString());
        LocalDate bd = patient.getDate_of_birth().toLocalDate();
        long year = ChronoUnit.YEARS.between(bd,LocalDate.now());
        String age = String.valueOf(year);
        response.add("Age: " + age);

        // Add last 10 visit information to the response
        response.add("Last 10 Visits:");
        for (Visit v : lastTenVisits) {
            String visitData = "Visit ID: " + v.getId()
                    + "\n Doctor Name: " + v.getDoctor().getName()
                    + "\n Department Title: " + v.getDepartment().getTitle()
                    + "\n Date: " + v.getDate().toString()
                    + "\n Token Number: " + v.getToken().toString();
            response.add(visitData);
        }

        return response;
    }

}
