package com.example.twentyjune.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.twentyjune.Entity.EcommerceEntity;
import com.example.twentyjune.Service.EcommerceService;

@RestController
public class EcommerceController {
    @Autowired
    EcommerceService stuSer;

    @PostMapping("/postData")
    public EcommerceEntity saveData(@RequestBody EcommerceEntity data){
        return stuSer.saveData(data);
    }
    @GetMapping("/get")
    public  List<EcommerceEntity>getData(){
    return stuSer.getAllData();
 }
}
