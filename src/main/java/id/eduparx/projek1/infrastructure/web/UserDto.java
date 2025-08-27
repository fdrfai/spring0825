package id.eduparx.projek1.infrastructure.web;

import java.util.Set;

import jakarta.validation.constraints.NotBlank;

public record UserDto (
    Long id,

    @NotBlank(message = "email wajib")
    String email,
    
    @NotBlank(message = "nama wajib")
    String name,

    @NotBlank(message = "password wajib")
    String passwordHash,

    @NotBlank(message = "role wajib")
    Set<String> roles
    
){}
