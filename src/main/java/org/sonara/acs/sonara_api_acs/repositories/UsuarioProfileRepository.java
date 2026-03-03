package org.sonara.acs.sonara_api_acs.repositories;

import org.sonara.acs.sonara_api_acs.entities.UsuarioProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioProfileRepository extends JpaRepository<UsuarioProfile, Long> {
    Optional<UsuarioProfile> findByUsuario_Id(Long usuarioId);
    Optional<UsuarioProfile> findByUsuario_Email(String email);
    boolean existsByUsuario_Id(Long usuarioId);

}