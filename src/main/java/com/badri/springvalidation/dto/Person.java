package com.badri.springvalidation.dto;


import com.badri.springvalidation.validation.constraint.MomIsWatching;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Person {

    @NotBlank(message = "Name must not be empty")
    @Size(min = 2, max = 15, message = "Name must be between 2 and 15 characters")
    @MomIsWatching(message = "Имя содержит хуевое слово \uD83D\uDE24")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "age must be positive")
    @Max(value = 100, message = "Age looks unrealistic")
    private Integer age;

    @NotBlank(message = "Email must not be empty")
    @Email(message = "Email must be valid")
    private String email;
}
