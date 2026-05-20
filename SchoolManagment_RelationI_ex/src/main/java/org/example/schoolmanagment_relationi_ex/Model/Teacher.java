package org.example.schoolmanagment_relationi_ex.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name must not be empty")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Age must not be null")
    @Min(value = 22, message = "Age must be at least 22")
    @Column(nullable = false)
    private Integer age;

    @Email(message = "Email must be valid")
    @NotEmpty(message = "Email must not be empty")
    @Column(nullable = false, unique = true)
    private String email;

    @NotNull(message = "Salary must not be null")
    @Positive(message = "Salary must be a positive number")
    @Column(nullable = false)
    private Double salary;

    @OneToOne(mappedBy = "teacher", cascade = CascadeType.ALL)
    private Address address;
}
