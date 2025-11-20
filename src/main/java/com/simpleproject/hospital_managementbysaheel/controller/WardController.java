package com.simpleproject.hospital_managementbysaheel.controller;

import com.simpleproject.hospital_managementbysaheel.model.Ward;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ward/apis")
public class WardController {

    HashMap<Integer, Ward> wardDb = new HashMap<>();

    // CREATE
    @PostMapping("/save")
    public String saveWard(@RequestBody Ward ward) {
        wardDb.put(ward.getWardNo(), ward);
        return "Ward saved successfully!";
    }

    // READ - single
    @GetMapping("/get/{id}")
    public Ward getWard(@PathVariable int id) {
        return wardDb.get(id);
    }

    // READ - all
    @GetMapping("/getAll")
    public Map<Integer, Ward> getAllWards() {
        return wardDb;
    }


    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteWard(@PathVariable int id) {
        wardDb.remove(id);
        return "Ward deleted successfully!";
    }
}
