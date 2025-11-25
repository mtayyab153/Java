package com.example.FGPC_HMS.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.sql.Date;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO,generator="native")
    @GenericGenerator(name = "native",strategy = "native")
    private Integer doctor_id;

    private String name;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Date date_of_birth;

    @Column(columnDefinition = "date default now()")
    private Date joining_date;


    private Date leaving_date;

    @Column(columnDefinition = "boolean default true")
    private boolean currently_on_duty;


    @OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Department.class)
    @JoinColumn(name = "department_id",referencedColumnName = "department_id")
    @JsonBackReference
    private Department department;
//
    @OneToOne(mappedBy = "inCharge_id",targetEntity = Sub_Department.class)
    @JsonIgnore
    private Sub_Department subDepartment;



    public enum Gender{
        Male,Female
    }

    @OneToMany(mappedBy = "doctor")
    private List<Visit> visits;

}
