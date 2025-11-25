package com.example.FGPC_HMS.Controller;

import com.example.FGPC_HMS.Model.Patient_visit;
import com.example.FGPC_HMS.Service.OPD_service;
import com.example.FGPC_HMS.Queue.Queue_Management;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping(value = "/OPD",produces = {MediaType.APPLICATION_JSON_VALUE,MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins="*")
public class OPD_Controller {

    @Autowired
    OPD_service opdService;

    @GetMapping(value = "/get_today_opd_list")
    public HashMap<String, List<String>> get_today_opd_list(){
        return opdService.get_today_opd_list();
    }

    @PostMapping(value = "/create_visit")
    public Patient_visit create_visit(@RequestParam Integer mrn,@RequestParam String department,@RequestParam String sub_dep){
        return opdService.visit_created(mrn,department,sub_dep);
    }

    @GetMapping(value = "/generate_queue_from_opd_list")
    public List<String> generate_queue_from_opd_list(){
        return opdService.create_queue_from_opd_list();
    }

    @GetMapping(value = "/get_list_queue")
    public List<String> get_list_queue(){
        return opdService.get_list_queue();
    }

    @GetMapping(value = "/enqueue_token")
    public List<Integer> enqueue_token(@RequestParam String title,@RequestParam Integer token){
        return opdService.enqueue_token(title,token);
    }

    @GetMapping(value = "/dequeue_token")
    public Integer dequeue_token(@RequestParam String title){
        return opdService.dequeue_token(title);
    }

    @GetMapping(value = "/get_list_of_tokens_in_queue")
    public List<Integer> get_list_of_tokens_in_queue(@RequestParam String title){
        return opdService.get_list_of_tokens_in_queue(title);
    }


}
