package com.example.FGPC_HMS.Model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO,generator="native")
    @GenericGenerator(name = "native",strategy = "native")
    private Integer department_id;

    private String title;

    @OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Doctor.class)
    @JoinColumn(name = "inCharge_id",referencedColumnName = "doctor_id")
    @JsonManagedReference
    private Doctor inCharge_id;


    @OneToMany(mappedBy = "department",fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Sub_Department.class)
    @JsonManagedReference
    private Set<Sub_Department> sub_departments = new HashSet<>();
//
    @OneToMany(mappedBy = "department",fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Doctor.class)
    @JsonManagedReference
    private Set<Doctor> doctors = new HashSet<>();

    @OneToMany(mappedBy = "department")
    private List<Visit> visits;


}
