package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface Patient_repositary extends JpaRepository<Patient, Integer> {


    // find by relationships son & daughter and the age is > 18 years (now date() - date_of_birth)
    @Query(value = "SELECT * FROM `patient` WHERE relationship_family = 'Son' || relationship_family = 'Daughter' ",nativeQuery = true)
    List<Patient> findByRelationship();

}
