package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Patient;
import com.example.FGPC_HMS.Model.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Visit_Repo extends JpaRepository<Visit, Long> {

    List<Visit> findTop10ByPatientMrnOrderByDateDesc(Integer patientId);

}
