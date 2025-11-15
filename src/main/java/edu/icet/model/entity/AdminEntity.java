package edu.icet.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class AdminEntity {

    @Id
    private String adminId;
    private String name;
    private String email;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
