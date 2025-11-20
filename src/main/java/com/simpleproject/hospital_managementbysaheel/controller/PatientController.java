package com.simpleproject.hospital_managementbysaheel.controller;

import com.simpleproject.hospital_managementbysaheel.model.Patient;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/Patient/apis")
public class PatientController {
    HashMap<Integer, Patient>PatientMapDb=new HashMap<>();
    @PostMapping("/savepatient")
    public String saveAllPatients(@RequestBody Patient patient){
        PatientMapDb.put(patient.getPatientId(),patient);
        System.out.println("patient saved successfully!!!"+PatientMapDb);
        return "Patient SAVED SUCCESSFULLYYY!!!";

    }
    @GetMapping("/patient/{id}")
    public Patient getPatientById(@PathVariable int id){
        Patient patient=PatientMapDb.get(id);
    //    System.out.print("the patient saved"+patient);
        return patient;
    }
    @GetMapping("/getAll")
    public Map<Integer,Patient>getAllPatient(){
        return PatientMapDb;
    }
    @DeleteMapping("/delete/{id}")
    public String deletePatient(@PathVariable int id){
        PatientMapDb.remove(id);
        return "patient removed successfully!!!";
    }

}
