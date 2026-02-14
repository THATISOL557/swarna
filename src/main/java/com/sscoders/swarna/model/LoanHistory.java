package com.sscoders.swarna.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table
@Builder
public class LoanHistory {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    private LocalDate paymentDate;

    @Positive
    private Double amountPaid;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "loan_id", nullable = false)
    private Loan loan;

    // Loan status (OPEN, CLOSED, DEFAULTED)
    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private LoanStatus loanStatus;

    // Customer status (ACTIVE, INACTIVE, BLACKLISTED)
    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private CustomerStatus customerStatus;

}
