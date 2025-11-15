package edu.icet.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class TrainerEntity {

    @Id
    private String trainerId;
    private String name;
    private String address;
    private double salary;
    private String phoneNumber;
    private String email;
    private LocalDate dob;
    private int experiencesYear;
    private String qualification;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @OneToMany(mappedBy = "trainer")
    private Set<MemberEntity> members;
}
