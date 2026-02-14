package com.sscoders.swarna.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table
@Builder
public class Mandal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mandal_id")
    private Integer id;

    @NotBlank
    @Size(max = 100, message = "Mandal name cannot exceed 100 characters")
    private String mandalName;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "mandal_id_fk")
    private Mandal mandal;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "district_id_fk")
    private District district;

    @OneToMany(mappedBy = "mandal", cascade = CascadeType.PERSIST, orphanRemoval = true)
    @JsonManagedReference
    @JsonIgnore
    private List<Village> villages=new ArrayList<>();
}
