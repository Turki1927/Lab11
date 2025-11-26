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
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Category Id should not be null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;

    @NotEmpty(message = "Title should not be null")
    @Size(min = 4, max = 20, message = "Title should be between 4 and 20 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String title;

    @NotEmpty(message = "Content should not be null")
    @Size(min = 10, max = 100,message = "Content should be between 10 and 100 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String content;

    @NotNull(message = "User Id should not be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(columnDefinition = "date default (current_date)")
    private LocalDate publishDate;
}
