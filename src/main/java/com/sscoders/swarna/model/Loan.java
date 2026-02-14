package com.sscoders.swarna.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive
    private Double principalAmount;

    @Positive
    private Double interestRate;

    @NotNull
    private LocalDate disbursalDate;

    @Positive
    private Integer durationInMonths;

    @NotNull
    private String customerStatus;

    @NotNull
    private String type;

    private String loanStatus;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "customer_id_fk")
    private Customer customer;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<Ornament> ornaments;

    @OneToMany(mappedBy = "loan", cascade = CascadeType.ALL)
    private List<LoanHistory> history;
}
