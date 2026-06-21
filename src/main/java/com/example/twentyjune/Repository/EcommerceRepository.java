package com.example.twentyjune.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.twentyjune.Entity.EcommerceEntity;
@Repository
public interface EcommerceRepository extends  JpaRepository<EcommerceEntity,Integer>{

}
