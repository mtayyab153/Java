package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Doctor_Repo extends JpaRepository<Doctor,Integer> {
}
