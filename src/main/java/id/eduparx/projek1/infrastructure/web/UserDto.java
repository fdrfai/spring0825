package id.eduparx.projek1.infrastructure.web;

import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserDto (
    Long id,

    @NotBlank(message = "email wajib")
    String email,
    
    @NotBlank(message = "nama wajib")
    String name,

    @NotBlank(message = "password wajib")
    String passwordHash,

    @NotNull(message = "role wajib")
    Set<String> roles
    
){}
