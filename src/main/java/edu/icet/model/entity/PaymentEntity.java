package edu.icet.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class PaymentEntity {

    @Id
    private String paymentId;
    private double amount;
    private LocalDate payDate;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private MemberEntity member;
}
