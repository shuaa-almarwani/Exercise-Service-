package com.example.Exercise.Service.Modle;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor

public class NewsArticle {
    @NotNull(message = "ID cannot be null")
    private String ID ;
    @NotEmpty(message = "Title cannot be null")
    @Size(max = 100, message = "Title maximum length is 100 characters")
    private String title;
    @NotEmpty(message = "Author cannot be null")
    @Size(min = 5, max = 20, message = "Author must be more than 4 and max 20 characters")
    private String author;
    @NotEmpty(message = "Content cannot be null")
    @Size(min = 201, message = "Content must be more than 200 characters")
    private String content;
    @NotEmpty(message = "Category cannot be null")
    @Pattern(regexp = "^(politics|sports|technology)$", message = "Category must be politics, sports or technology only")
    private String category;
    @NotEmpty(message = "Image URL cannot be null")
    private String imageUrl;
    private boolean isPublished = false;
    private LocalDate puplishDate ;
}
