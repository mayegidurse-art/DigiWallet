package com.orion.DigiWallet.model;

import jakarta.persistence.*;
import jdk.jfr.Unsigned;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "Students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int StdId;

    private String name;

    private LocalDate DOB;

    @Transient
    private int age;

    private LocalDateTime DOA;

    @PrePersist
    public void prePersist(){

        this.DOA = LocalDateTime.now();

    }

}
