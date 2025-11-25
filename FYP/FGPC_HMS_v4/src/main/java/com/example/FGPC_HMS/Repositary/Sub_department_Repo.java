package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Sub_Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Sub_department_Repo extends JpaRepository<Sub_Department,Integer> {
}
