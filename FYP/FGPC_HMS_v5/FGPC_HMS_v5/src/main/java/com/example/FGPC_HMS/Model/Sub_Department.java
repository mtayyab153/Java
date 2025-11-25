package com.example.FGPC_HMS.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;

import java.util.ArrayList;
import java.util.List;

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

    private String room_number;

    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Department.class)
    @JoinColumn(name = "department_id",referencedColumnName = "department_id",nullable = false)
    @JsonBackReference
    private Department department;

    @OneToOne(fetch = FetchType.EAGER,cascade = CascadeType.PERSIST,targetEntity = Doctor.class)
    @JoinColumn(name = "inCharge_id",referencedColumnName = "doctor_id",unique = true)
    private Doctor inCharge_id;


    @Column(columnDefinition = "boolean default false")
    private boolean MONDAY;
    @Column(columnDefinition = "boolean default false")
    private boolean TUESDAY;
    @Column(columnDefinition = "boolean default false")
    private boolean WEDNESDAY;
    @Column(columnDefinition = "boolean default false")
    private boolean THURSDAY;
    @Column(columnDefinition = "boolean default false")
    private boolean FRIDAY;
    @Column(columnDefinition = "boolean default false")
    private boolean SATURDAY;


    public boolean today_opd(String day){
        List<String> list = get_opd_days_list();
        if (list.contains(day)){
            return true;
        }
        return false;
    }

    private List<String> get_opd_days_list(){
        List<String> OPD = new ArrayList<>();
        if (MONDAY == true){
            OPD.add("MONDAY");
        }
        if (TUESDAY == true){
            OPD.add("TUESDAY");
        }
        if (WEDNESDAY == true){
            OPD.add("WEDNESDAY");
        }
        if (THURSDAY == true){
            OPD.add("THURSDAY");
        }
        if (FRIDAY == true){
            OPD.add("FRIDAY");
        }
        if (SATURDAY == true){
            OPD.add("SATURDAY");
        }
        return OPD;
    }
}
