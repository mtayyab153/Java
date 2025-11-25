package com.example.FGPC_HMS.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.util.Date;

@Getter
@Setter
@Entity
@Builder
public class Patient_visit {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO,generator="native")
    @GenericGenerator(name = "native",strategy = "native")
    private Integer visit_id;

    @ManyToOne
    @JoinColumn(name = "mrn",referencedColumnName = "mrn",nullable = false)
    @JsonBackReference
    private Patient patient;

    private Integer token_no;


    private String department;

    private String sub_department;

    private Date date;




}
