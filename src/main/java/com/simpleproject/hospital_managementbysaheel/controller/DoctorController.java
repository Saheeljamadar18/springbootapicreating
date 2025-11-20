package com.simpleproject.hospital_managementbysaheel.controller;

import com.simpleproject.hospital_managementbysaheel.model.Doctor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/doctor/apis")
public class DoctorController {
    Map<Integer, Doctor>doctorMapDb=new HashMap<>();
    @PostMapping("/save")
    public String saveDoctor(@RequestBody Doctor doctor){
        doctorMapDb.put(doctor.getId(), doctor);
        System.out.println("doctor saved: "+doctorMapDb);
        return "Doctor saved successfully!!!";
    }

    @GetMapping("/doctor/{id}")
   public Doctor getDoctorById(@PathVariable int id){
        //path variable
     Doctor doctor=doctorMapDb.get(id);
     return doctor;
   }
   @GetMapping("/doctor/All")
   public Map<Integer,Doctor>getAllDoctor()
   {
       return doctorMapDb;
   }

    @DeleteMapping("/delete/{id}")
   public String deleteById(@PathVariable int id){
        doctorMapDb.remove(id);
        return "deleted successfully!!!";
   }


}
