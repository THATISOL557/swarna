package com.sscoders.swarna.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table
@Builder
public class Ornament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String ornamentType; // e.g., gold chain, ring

    @Positive
    private Double weightInGrams;

    @Positive
    private Double valuationAmount;

    @NotNull(message = "Hallmark information is required")
    private Boolean hallmark;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;

    @Positive
    private Integer karat;


}
