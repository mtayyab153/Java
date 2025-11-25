package com.example.FGPC_HMS.Service;

import com.example.FGPC_HMS.Model.Organization;
import com.example.FGPC_HMS.Model.Family_Tree;
import com.example.FGPC_HMS.Model.Patient;
import com.example.FGPC_HMS.Repositary.Organization_repositary;
import com.example.FGPC_HMS.Repositary.Family_repositary;
import com.example.FGPC_HMS.Repositary.Patient_repositary;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import static java.sql.Date.valueOf;

@Service
public class Patient_service {

    @Autowired
    Patient_repositary patient_repositary;

    @Autowired
    Family_repositary family_repositary;

    @Autowired
    Organization_repositary organization_repositary;


    public Patient add_new_patient(Patient patient){
        patient = patient_repositary.save(patient);
        return patient;
    }

    public String update_patient_record(Patient patient){
        Optional<Patient> patient1 = patient_repositary.findById(patient.getMrn());
        if (patient1.isPresent()){
            patient.setRelationship_family(patient1.get().getRelationship_family());
            patient.setFamily(patient1.get().getFamily());
            patient_repositary.save(patient);
            return "Patient record update successfully";
        }else {
            return "Patient record not found";
        }
    }

    public Patient search_patient(Patient patient){
        if(patient.getMrn() != null){
            return search_patient_by_mrn(patient.getMrn());
        }else{
            return null;
        }
    }

    public Patient search_patient_by_mrn(Integer mrn){
            Optional<Patient> patient1 = patient_repositary.findById(mrn);
            return patient1.get();
    }

    public Organization search_organization(String title){
        Optional<Organization> organization = organization_repositary.findByTitle(title);

        if(organization.isPresent()){
            return organization.get();
        }
        return null;
    }

    public Organization create_organization(String title){

        Organization organization = search_organization(title);
        if(organization != null){
            return organization;
        }
        else {
            Organization organization1 = new Organization();
            organization1.setTitle(title);
            return organization_repositary.save(organization1);
        }
    }



    public List<Organization> list_organization(){
        return organization_repositary.findAll();
    }

    public String changing_Organization(Integer mrn,String organization_title){
        Optional<Patient> patient1 = patient_repositary.findById(mrn);

        if(patient1.isPresent()){
            if(patient1.get().getFamily() != null){
                Organization organization = search_organization(organization_title);
                if(organization == null){
                    organization = create_organization(organization_title);
                }
                patient1.get().getFamily().setOrganization(organization);
                patient_repositary.save(patient1.get());
                return "Patient mrn -> " + patient1.get().getMrn() + " added to organization -> " + organization.getOrganization_id();
            }
            else{
                return "Patient is not in any Family";
            }
        }else {
            return "Patient not Found";
        }

    }



    public Family_Tree search_family(Integer id){
        Optional<Family_Tree> family_tree = family_repositary.findById(id);
        if (family_tree.isPresent()){
            return family_tree.get();
        }
        return null;
    }

    public String add_new_family(Integer id,String organization_title){
        Optional<Patient> patient = patient_repositary.findById(id);

        if (patient.isPresent()){
            if(patient.get().getFamily() == null){
                Family_Tree newfamily = new Family_Tree();
                patient.get().setRelationship_family(Patient.relation.Owner);
                Organization organization = this.create_organization(organization_title);
                newfamily.setOrganization(organization);
                newfamily.getMembers().add(patient.get());
                patient.get().setFamily(newfamily);
                patient_repositary.save(patient.get());
                return "Patient is Add to new Family";
            }else {
                return "Patient is Already in Family";
            }
        }else {
            return "Patient not Found";
        }
    }

    @Transactional
    public String add_in_family(Integer mrn,Integer family_id,Patient.relation relation_family_owner){

        Optional<Patient> patient = patient_repositary.findById(mrn);
        if(patient.isPresent()){
            Optional<Family_Tree> family = family_repositary.findById(family_id);
            if(family.isPresent()){
                if(patient.get().getFamily() == null){
                    family.get().getMembers().add(patient.get());
                    family.get().setNo_family_member(family.get().getNo_family_member()+1);
                    patient.get().setFamily(family.get());
                    patient.get().setRelationship_family(relation_family_owner);
                    patient_repositary.save(patient.get());
                    return "Patient mrn = " +patient.get().getMrn() +" is added to family id = "+patient.get().getFamily().getFamily_id() + " with realtion of = " + relation_family_owner;
                }else {
                    return "patient is already in family";
                }
            }else {
                return "Family not found";
            }
        }
        return "Patient not Found";
    }

    @Transactional
    public String remove_from_family(Integer mrn,Integer family_id){

        Optional<Patient> patient = patient_repositary.findById(mrn);
        if(patient.isPresent()){
            Optional<Family_Tree> family = family_repositary.findById(family_id);
            if(family.isPresent()){
                if(patient.get().getFamily() != null){
                    if(patient.get().getFamily().getFamily_id() == family_id){
                        if (patient.get().getRelationship_family() != Patient.relation.Owner){
                            family.get().setNo_family_member(family.get().getNo_family_member()-1);
                            family.get().getMembers().remove(patient.get());
                            patient.get().setFamily(null);
                            patient.get().setRelationship_family(null);
                            patient_repositary.save(patient.get());
                            return "Patient mrn = " +patient.get().getMrn() +" is removed from family id = " + family_id ;
                        }else{
                            if(family.get().getNo_family_member() == 1){
                                family.get().setNo_family_member(family.get().getNo_family_member()-1);
                                family.get().getMembers().remove(patient.get());
                                patient.get().setFamily(null);
                                patient.get().setRelationship_family(null);
                                patient_repositary.save(patient.get());
                                family_repositary.deleteById(family.get().getFamily_id());
                                return "Patient mrn = " +patient.get().getMrn() +" is removed from family id = " + family_id ;
                            }else {
                                return "patient is the owner of family and the family have more member";
                            }

                        }
                    }else {
                        return "patient is not in that family";
                    }
                }else {
                    return "patient is not in any family";
                }
            }else {
                return "Family not found";
            }
        }
        return "Patient not Found";
    }


//    @Scheduled(cron = "")
    public void automatic_remove_from_faimly(){

        List<Patient> list = patient_repositary.findByRelationship();

        Iterator<Patient> iterator = list.iterator();

        while (iterator.hasNext()){
            Patient patient = iterator.next();
                if(valid_to_remove_from_family(patient.getDate_of_birth().toString())){

                    remove_from_family(patient.getMrn(),patient.getFamily().getFamily_id());
                    Optional<Patient> patient1 = patient_repositary.findById(patient.getMrn());
                    add_new_family(patient1.get().getMrn(),"General");
                }
        }
    }

    private boolean valid_to_remove_from_family(String date){

        LocalDate date1 = valueOf(date).toLocalDate();

        long year = ChronoUnit.YEARS.between(date1,LocalDate.now());
        if(year > 17){
           return true;
        }else {
            return false;
        }
    }

}
