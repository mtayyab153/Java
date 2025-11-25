package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Patient_visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Patient_visit_Repo extends JpaRepository<Patient_visit,Integer> {
}
