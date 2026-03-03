package org.sonara.acs.sonara_api_acs.services;

import org.sonara.acs.sonara_api_acs.dtos.LocalidadDTO;
import org.sonara.acs.sonara_api_acs.dtos.LocalidadDetailDTO;
import org.sonara.acs.sonara_api_acs.dtos.LocalidadUpdateDTO;
import org.sonara.acs.sonara_api_acs.entities.Localidad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface LocalidadService {

    List<LocalidadDTO> listAll();

    Page<LocalidadDTO> listPage(Pageable pageable);

    Localidad findById(Long id);

    void create(LocalidadUpdateDTO dto);

    void update(LocalidadUpdateDTO dto);

    void delete(Long id);

    LocalidadDetailDTO getDetail(Long id);



}
