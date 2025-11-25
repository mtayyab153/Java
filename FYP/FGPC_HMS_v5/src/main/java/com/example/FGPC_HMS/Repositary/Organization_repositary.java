package com.example.FGPC_HMS.Repositary;

import com.example.FGPC_HMS.Model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Organization_repositary extends JpaRepository<Organization,Integer> {

    Optional<Organization> findByTitle(String title);

}
