package org.sonara.acs.sonara_api_acs.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioUpdateDTO {
    @NotNull(message = "{msg.usuario.id.notNull}")
    private Long id;

    @NotBlank(message = "{msg.usuario.nombre.notEmpty}")
    @Size(max = 100, message = "{msg.usuario.nombre.size}")
    private String nombre;

    @NotBlank(message = "{msg.usuario.email.notEmpty}")
    @Email(message = "{msg.usuario.email.valid}")
    private String email;


    private String contrasenaHash;

    @NotNull(message = "{msg.usuario.fechaNacimiento.notNull}")
    private LocalDate fechaNacimiento;

    private Set<String> generosFavoritos;

    @NotNull(message = "{msg.usuario.localidadId.notNull}")
    private Long localidadId;

    private LocalDateTime fechaRegistro;

    // ─────────────────────────────────────
    // Roles seleccionados (ids de Role) - OBLIGATORIOS
    // ─────────────────────────────────────
    @NotEmpty(message = "{msg.user.roles.notempty}")
    private Set<Long> rolesIds = new HashSet<>();

}
