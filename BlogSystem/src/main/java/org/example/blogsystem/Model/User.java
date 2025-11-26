package org.example.blogsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "UserName should not be null")
    @Size(min = 5,max = 20,message = "UserName should be between 5 and 20 characters")
    @Column(columnDefinition = "varchar(20) unique not null")
    private String userName;

    @NotEmpty(message = "Password should not be null")
    @Pattern(
            regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&]).{8,}$",
            message = "Password must be at least 8 characters long and contain letters, digits, and special symbols"
    )
    @Size(min = 8, max = 20, message = "Password should be between 8 and 20 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;

    @NotEmpty(message = "Email should not be empty")
    @Size(min = 10, max = 50, message = "Email should be between 10 and 50 characters")
    @Email(message = "Invalid email format")
    @Column(columnDefinition = "varchar(50) unique not null")
    private String email;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date default (current_date)")
    private LocalDate registrationDate;
}
