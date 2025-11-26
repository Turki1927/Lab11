package org.example.blogsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "User Id should not be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @NotNull(message = "Post Id should not be null")
    @Column(columnDefinition = "int not null")
    private Integer postId;

    @NotEmpty(message = "Content should not be null")
    @Size(min = 10, max = 100,message = "Content should be between 10 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String content;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date default (current_date)")
    private LocalDate commentDate;
}
