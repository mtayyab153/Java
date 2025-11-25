package com.example.FGPC_HMS;

import com.example.FGPC_HMS.Model.*;
import com.example.FGPC_HMS.Repositary.*;
import com.github.javafaker.Faker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.sql.Date;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.IntStream;

//@Component
//public class DataGenerator implements ApplicationRunner {
//
//    private final Patient_repositary patientRepository;
//    private final Family_repositary familyTreeRepository;
//    private final Organization_repositary organizationRepository;
//    private final Doctor_Repo doctorRepository;
//    private final Department_Repo departmentRepository;
//    private final Sub_department_Repo subDepartmentRepository;
//    private final Faker faker;
//
//    @Autowired
//    public DataGenerator(Patient_repositary patientRepository,
//                         Family_repositary familyTreeRepository,
//                         Organization_repositary organizationRepository,
//                         Doctor_Repo doctorRepository,
//                         Department_Repo departmentRepository,
//                         Sub_department_Repo subDepartmentRepository,
//                         Faker faker) {
//        this.patientRepository = patientRepository;
//        this.familyTreeRepository = familyTreeRepository;
//        this.organizationRepository = organizationRepository;
//        this.doctorRepository = doctorRepository;
//        this.departmentRepository = departmentRepository;
//        this.subDepartmentRepository = subDepartmentRepository;
//        this.faker = faker;
//    }
//
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//        List<Patient> patientList = new ArrayList<>();
//
//        //generate patients
//        Patient patient1 = new Patient();
//        patient1.setName("joe");
//    }


    // Other repository autowiring...

//    @Override
//    public void run(ApplicationArguments args) {
//        if (dataExists()) {
//            System.out.println("Data already exists in the database.");
//            return;
//        }
//
//        // Data generation logic here...
//
//        // Generate Organizations
//        IntStream.rangeClosed(1, 3).forEach(i -> {
//            Organization organization = new Organization();
//            organization.setTitle(faker.company().name());
//            organizationRepository.save(organization);
//        });
//
//        // Generate Doctors
//        IntStream.rangeClosed(1, 3).forEach(i -> {
//            Doctor doctor = new Doctor();
//            doctor.setName(faker.name().fullName());
//            doctor.setGender(faker.options().option(Doctor.Gender.values()));
////            doctor.setSubDepartment(subDepartmentRepository.findById(faker.number().numberBetween(1, 20)).orElse(null));
//            doctorRepository.save(doctor);
//        });
//
//        // Generate Departments
//        IntStream.rangeClosed(1, 3).forEach(i -> {
//            Department department = new Department();
//            department.setTitle(faker.job().field());
//            department.setInCharge_id(doctorRepository.findById(faker.number().numberBetween(1, 5)).orElse(null));
//            departmentRepository.save(department);
//        });
//
//
//        // Generate Sub-Departments
//        IntStream.rangeClosed(1, 3).forEach(i -> {
//            Sub_Department subDepartment = new Sub_Department();
//            subDepartment.setTitle(faker.job().keySkills());
//            subDepartment.setDepartment(departmentRepository.findById(faker.number().numberBetween(1, 10)).orElse(null));
//            subDepartment.setInCharge_id(doctorRepository.findById(faker.number().numberBetween(1, 10)).orElse(null));
//            subDepartmentRepository.save(subDepartment);
//        });
//
//        // Generate Patients
//        IntStream.rangeClosed(1, 5).forEach(i -> {
//            Date dateOfBirth = faker.date().between(
//                    new GregorianCalendar(1950, Calendar.JANUARY, 1).getTime(),
//                    new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime()
//            );
//            String cnicPattern = "[0-9]{5}-[0-9]{7}-[0-9]{1}";
//            String cnic = faker.regexify(cnicPattern);
//
//            Patient patient = new Patient();
//            patient.setName(faker.name().fullName());
//            patient.setFather_name("John Doe");
//            patient.setCnic(cnic);
//            patient.setGender(faker.options().option(Patient.Gender.values()));
//            patient.setAddress(faker.address().streetAddress());
//            patient.setContact_no(faker.phoneNumber().phoneNumber());
//            patient.setDate_of_birth((java.sql.Date) dateOfBirth);
////            patient.setBloodGroup(faker.options().option(Patient.BloodGroup.values()));
////            patient.setDoctor(doctorRepository.findById(faker.number().numberBetween(1, 50)).orElse(null));
//            patientRepository.save(patient);
//        });
//
//
//
//        // Generate Family Trees
//        IntStream.rangeClosed(1, 3).forEach(i -> {
//            Family_Tree familyTree = new Family_Tree();
////            familyTree.setOrganization();
////            familyTree.setRelation(faker.options().option(FamilyTree.Relation.values()));
////            familyTree.setPatient(patientRepository.findById(faker.number().numberBetween(1, 100)).orElse(null));
//            familyTreeRepository.save(familyTree);
//        });
//    }
//
//    private boolean dataExists() {
//        return !patientRepository.findAll().isEmpty()
//                || !familyTreeRepository.findAll().isEmpty()
//                || !organizationRepository.findAll().isEmpty()
//                || !doctorRepository.findAll().isEmpty()
//                || !departmentRepository.findAll().isEmpty()
//                || !subDepartmentRepository.findAll().isEmpty();
//    }
//}


//@Component
//public class DataGenerator implements ApplicationRunner {
//
//    private final Patient_repositary patientRepository;
//    private final Family_repositary familyTreeRepository;
//    private final Organization_repositary organizationRepository;
//    private final Doctor_Repo doctorRepository;
//    private final Department_Repo departmentRepository;
//    private final Sub_department_Repo subDepartmentRepository;
//    private final Faker faker;
//
//    @Autowired
//    public DataGenerator(Patient_repositary patientRepository,
//                         Family_repositary familyTreeRepository,
//                         Organization_repositary organizationRepository,
//                         Doctor_Repo doctorRepository,
//                         Department_Repo departmentRepository,
//                         Sub_department_Repo subDepartmentRepository,
//                         Faker faker) {
//        this.patientRepository = patientRepository;
//        this.familyTreeRepository = familyTreeRepository;
//        this.organizationRepository = organizationRepository;
//        this.doctorRepository = doctorRepository;
//        this.departmentRepository = departmentRepository;
//        this.subDepartmentRepository = subDepartmentRepository;
//        this.faker = faker;
//    }
//
//    @Override
//    public void run(ApplicationArguments args) throws Exception {
//        List<Patient> patientList = new ArrayList<>();
//
//        //generate patients
//        Patient patient1 = new Patient();
//        patient1.setName("john doe");
//        patient1.setDate_of_birth(Date.valueOf("2005-03-19"));
//        patient1.setFather_name("john father");
//        patient1.setCnic("1720112345678");
//        patient1.setAddress("Peshawar");
//        patient1.setContact_no("03339876543");
//        patient1.setGender(Patient.Gender.Male);
//
//        Patient patient2 = new Patient();
//        patient2.setName("john kim");
//        patient2.setDate_of_birth(Date.valueOf("2005-03-19"));
//        patient2.setFather_name("kim father");
//        patient2.setCnic("1720187343478");
//        patient2.setAddress("Mardan");
//        patient2.setContact_no("03239889543");
//        patient2.setGender(Patient.Gender.Male);
//
//        patientList.add(patient1);
//        patientList.add(patient2);
//
//        patientRepository.saveAll(patientList);
//    }
//}