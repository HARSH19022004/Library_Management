package com.example.minor_project2.dtos;

import com.example.minor_project2.models.Admin;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateAdminRequest {
    @NotBlank
    private String name;

    private String username;
    private String password;

    @NotBlank
    private String email;

    private String country;

    public Admin convertTo() {
        return Admin.builder()
                .name(this.name)
                .build();
    }

}
