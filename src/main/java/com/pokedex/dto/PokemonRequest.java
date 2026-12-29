package com.pokedex.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import jakarta.validation.constraints.AssertTrue;

public record PokemonRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre admite máximo 100 caracteres")
        String nombre,

        @NotBlank(message = "El tipo es obligatorio")
        @Size(max = 30, message = "El tipo admite máximo 30 caracteres")
        String tipo,

        @Size(max = 30, message = "El tipo secundario admite máximo 30 caracteres")
        String tipoSecundario,

        @Size(max = 255, message = "La descripción admite máximo 255 caracteres")
        String descripcion,

        @Size(max = 500, message = "La imagen admite máximo 500 caracteres")
        String imagenUrl,

        @NotNull(message = "El nivel es obligatorio")
        @Min(value = 1, message = "El nivel mínimo es 1")
        @Max(value = 100, message = "El nivel máximo es 100")
        Integer nivel,

        @Min(value = 0, message = "El HP mínimo es 0")
        @Max(value = 100, message = "El HP máximo es 100")
        Integer hp,

        @PastOrPresent(message = "La fecha de captura no puede ser futura")
        LocalDate fechaCaptura,

        @NotNull(message = "El entrenador es obligatorio")
        Long entrenadorId
) {
        @AssertTrue(message = "El segundo tipo debe ser diferente al primero")
        public boolean isTiposDiferentes() {
            return tipo == null || !tipo.equalsIgnoreCase(tipoSecundario);
    }
}