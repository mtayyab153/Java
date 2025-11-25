package com.example.FGPC_HMS.Controller;

import com.example.FGPC_HMS.Model.Family_Tree;
import com.example.FGPC_HMS.Model.Organization;
import com.example.FGPC_HMS.Model.Patient;
import com.example.FGPC_HMS.Service.Patient_service;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.security.web.context.HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY;

@RestController
@RequestMapping(produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class Home {

    @Autowired
    Patient_service patient_service;


//////////////////Patient//////////////////////////////////////////////////////////////

    @PostMapping(value = "/")
    public Patient register_patient(@RequestBody Patient patient){
        return patient_service.add_new_patient(patient);
    }

    @PutMapping(value = "/update_Patient")
    public String update_patient(@RequestBody Patient patient){
        return patient_service.update_patient_record(patient);
    }

    @GetMapping(value = "/search_patient")
    public Patient search_patient(@RequestBody Patient patient){
        return patient_service.search_patient(patient);

    }
////////////////////////////////////////////////////////////////////////////////

//////////////////Organization//////////////////////////////////////////////////////////////
    @PostMapping(value = "/create_organization")
    public Organization create_organization(@RequestParam String title){
        return patient_service.create_organization(title);
    }

    @GetMapping(value = "/list_organization")
    public List<Organization> list_organization(){
        return patient_service.list_organization();
    }

    @PutMapping(value = "/changing_organization")
    public String changing_Organization(@RequestParam Integer mrn,@RequestParam String organization_title){

        return patient_service.changing_Organization(mrn,organization_title);

    }


////////////////////////////////////////////////////////////////////////////////

///////////////////Family/////////////////////////////////////////////////////////////
    @PutMapping(value = "/create_new_family")
    public String create_new_family(@RequestParam Integer mrn,@RequestParam String organization_title){

        return patient_service.add_new_family(mrn,organization_title);

    }


    @GetMapping(value = "/search_family")
    public Family_Tree search_family(@RequestParam Integer id){

        return patient_service.search_family(id);

    }

    @PutMapping(value = "/add_in_family")
    public String add_in_family(@RequestParam Integer mrn,@RequestParam Integer family_id,@RequestParam String relation){

        return patient_service.add_in_family(mrn,family_id,Patient.relation.valueOf(relation));

    }

    @PutMapping(value = "/remove_from_family")
    public String remove_from_family(@RequestParam Integer mrn,@RequestParam Integer family_id){

        return patient_service.remove_from_family(mrn,family_id);

    }

    @GetMapping(value = "/check_valid_in_family")
    public String check_valid_in_family(){

       patient_service.automatic_remove_from_faimly();
        return "process completed";
    }

////////////////////////////////////////////////////////////////////////////////



//    public void login(HttpServletRequest req, String user, String pass) {
//        UsernamePasswordAuthenticationToken authReq
//                = new UsernamePasswordAuthenticationToken(user, pass);
//        Authentication auth = authManager.authenticate(authReq);
//
//        SecurityContext sc = SecurityContextHolder.getContext();
//        sc.setAuthentication(auth);
//        HttpSession session = req.getSession(true);
//        session.setAttribute(SPRING_SECURITY_CONTEXT_KEY, sc);
//    }
}
