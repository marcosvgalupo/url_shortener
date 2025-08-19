package me.shorten.shorten.dtos;


import jakarta.validation.constraints.*;

public record CreateUserDTO(

        @NotBlank(message = "User's first name is required")
        String firstName,

        @NotBlank(message = "User's last name is required")
        String lastName,

        @Email(message = "Invalid email format")
        String email,

        @NotNull(message = "The password is required")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
                message = "The password is not strong enough"
        )
        String password
) {}
