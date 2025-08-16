package com.example.minor_project2.dtos;

import com.example.minor_project2.models.Author;
import com.example.minor_project2.models.Book;
import com.example.minor_project2.models.Genre;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookRequest {
    @NotBlank
    private String name;
    private Boolean isAvailable;
    @NotNull
    private Genre genre;
    @NotBlank(message = "Author name is empty or blank")
    private String authorName;

    @Email
    @NotBlank
    private String authorEmail;

    private String authorCountry;

    public Book convertToBook(){
        return Book.builder()
                .name(this.name)
                .genre(this.genre)
                .isAvailable(this.isAvailable == null || this.isAvailable)
                .issueCount(0L)
                .author(
                        Author.builder()
                                .name(this.authorName)
                                .email(authorEmail)
                                .country(authorCountry)
                                .build()
                )
                .build();
    }
}
