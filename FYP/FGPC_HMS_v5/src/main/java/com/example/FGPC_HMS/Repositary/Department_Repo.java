package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Department_Repo extends JpaRepository<Department,Integer> {


    Department findByTitle(String title);
}
