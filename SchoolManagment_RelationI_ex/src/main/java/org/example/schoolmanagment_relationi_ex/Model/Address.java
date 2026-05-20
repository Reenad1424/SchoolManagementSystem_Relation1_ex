package org.example.schoolmanagment_relationi_ex.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Address {

    @Id
    private Integer id;

    @NotEmpty(message = "Area must not be empty")
    @Column(nullable = false)
    private String area;

    @NotEmpty(message = "Street must not be empty")
    @Column(nullable = false)
    private String street;

    @NotNull(message = "Building number must not be null")
    @Column(nullable = false)
    private Integer buildingNumber;

    @OneToOne
    @MapsId
    @JoinColumn(name = "teacher_id")
    @JsonIgnore
    private Teacher teacher;
}
