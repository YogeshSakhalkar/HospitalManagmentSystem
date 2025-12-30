package com.example.hospitalManagmentSystem.entity;

import com.example.hospitalManagmentSystem.entity.enums.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@ToString
@Getter
@Setter
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDate birthDate;

    private String email;

    private String gender;

    @Enumerated(value = EnumType.STRING)
    private BloodGroupType bloodGroup;

   // @OneToOne(cascade = {CascadeType.PERSIST,CascadeType.MERGE})

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)//if delete is called then insurance will be deleted
    @JoinColumn(name = "patient_insurance", unique = true)
    private  Insurance insurance;
    //// owning side

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
   // @ToString.Exclude
    private Set<Appointment>appointments = new HashSet<>();
    //inverse side
}
