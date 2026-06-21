package com.example.twentyjune.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.twentyjune.Entity.EcommerceEntity;
import com.example.twentyjune.Repository.EcommerceRepository;

@Service
public class EcommerceService {
    @Autowired
    EcommerceRepository stuRepo;

    public EcommerceEntity  saveData (EcommerceEntity data){
        return stuRepo.save(data);
    }

   public List<EcommerceEntity>getAllData(){
    return stuRepo.findAll();
   } 
}
