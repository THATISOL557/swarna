package com.sscoders.swarna.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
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
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Integer id;

    @NotBlank
    @Size (max = 100, message = "Name cannot exceed 100 characters")
    private String fullName;

    @Email
    @NotBlank
    private String email;

    @Pattern(regexp = "\\d{10}", message = "Mobile number must be 10 digits")
    private String mobile;

    @Pattern(regexp = "\\d{12}", message = "Aadhar number must be 12 digits")
    private String aadhar;

    @NotBlank
    @Size (max = 100, message = "Relation name cannot exceed 100 characters")
    private String relationshipName;

    @NotBlank
    private String relationType;

    @Past
    private LocalDate dob;

    private String gender;

    @OneToOne
    @JoinColumn(name = "country_id_fk", nullable = false)
    private Country country;

    @OneToOne
    @JoinColumn(name = "state_id_fk", nullable = false)
    private State state;

    @OneToOne
    @JoinColumn(name = "district_id_fk", nullable = false)
    private District district;

    @OneToOne
    @JoinColumn(name = "mandal_id_fk", nullable = false)
    private Mandal mandal;

    @OneToOne
    @JoinColumn(name = "village_id_fk", nullable = false)
    private Village village;

}
