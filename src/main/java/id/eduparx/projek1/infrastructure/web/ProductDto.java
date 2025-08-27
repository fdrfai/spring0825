package id.eduparx.projek1.infrastructure.web;

import jakarta.validation.constraints.*;

// data transfer object
public record ProductDto(
    Long id,

    @NotBlank(message = "Nama wajib diisi")
    String nama,

    @NotNull
    @Min(value = 0,message = "Stok minimal 0")
    Integer stok
){}
