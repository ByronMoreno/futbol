package com.ligas.futbol.auth.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ligas.futbol.common.emun.BloodType;
import com.ligas.futbol.common.emun.Status;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.context.annotation.Bean;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant modifiedAt;

    private String name;
    private String lastName;
    private String dni;
    private String phoneNumber;
    private String address;
    private BloodType bloodType;
    private String gender;
    private LocalDate birthDate;
    private String email;
    @Enumerated(EnumType.STRING)
    private Status status = Status.ACTIVE;

    /// Relacion uno a uno con user
    @OneToOne(mappedBy = "person")
    /// @JsonIgnore  simple solo se aqui aqui
    @JsonBackReference
    private User user;
}
