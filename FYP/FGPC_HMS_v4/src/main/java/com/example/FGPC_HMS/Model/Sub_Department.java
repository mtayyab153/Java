package com.example.FGPC_HMS.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

@Getter
@Setter
@Entity
@Table(name = "sub_department")
public class Sub_Department {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO,generator="native")
    @GenericGenerator(name = "native",strategy = "native")
    private Integer sub_department_id;

    private String title;

    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Department.class)
    @JoinColumn(name = "department_id",referencedColumnName = "department_id",nullable = false)
    @JsonBackReference
    private Department department;

    @OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Doctor.class)
    @JoinColumn(name = "inCharge_id",referencedColumnName = "doctor_id",unique = true)
    private Doctor inCharge_id;


    @Column(columnDefinition = "boolean default false")
    private boolean Mon;

    @Column(columnDefinition = "boolean default false")
    private boolean Tue;
    @Column(columnDefinition = "boolean default false")
    private boolean Wed;
    @Column(columnDefinition = "boolean default false")
    private boolean Thur;
    @Column(columnDefinition = "boolean default false")
    private boolean Fri;
    @Column(columnDefinition = "boolean default false")
    private boolean Sat;

}
