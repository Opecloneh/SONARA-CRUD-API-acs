package org.sonara.acs.sonara_api_acs.services;

import org.sonara.acs.sonara_api_acs.dtos.*;
import org.sonara.acs.sonara_api_acs.entities.Roles;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Set;
import java.util.List;

public interface UsuarioService {
    Page<UsuarioDTO> list(Pageable pageable);
    UsuarioUpdateDTO getForEdit(Long id);
    UsuarioDTO create(UsuarioCreateDTO dto);
    UsuarioDTO update(UsuarioUpdateDTO dto, Set<Roles> roles);
    void delete(Long id);
    UsuarioDetailDTO getDetail(Long id);
    List<UsuarioDTO> listAll(Sort name);

}
