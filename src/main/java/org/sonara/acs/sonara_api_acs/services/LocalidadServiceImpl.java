package org.sonara.acs.sonara_api_acs.services;


import org.sonara.acs.sonara_api_acs.dtos.LocalidadDTO;
import org.sonara.acs.sonara_api_acs.dtos.LocalidadDetailDTO;
import org.sonara.acs.sonara_api_acs.dtos.LocalidadUpdateDTO;
import org.sonara.acs.sonara_api_acs.entities.Localidad;
import org.sonara.acs.sonara_api_acs.exceptions.DuplicateResourceException;
import org.sonara.acs.sonara_api_acs.exceptions.ResourceNotFoundException;
import org.sonara.acs.sonara_api_acs.mappers.LocalidadMapper;
import org.sonara.acs.sonara_api_acs.repositories.LocalidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LocalidadServiceImpl implements LocalidadService{

    @Autowired
    LocalidadRepository localidadRepository;

    @Override
    public List<LocalidadDTO> listAll() {
        return localidadRepository.findAll()
                .stream()
                .map(LocalidadMapper::toDTO)
                .toList();
    }

    @Override
    public Page<LocalidadDTO> listPage(Pageable pageable) {
        return localidadRepository.findAll(pageable).map(LocalidadMapper::toDTO);
    }

    @Override
    public Localidad findById(Long id) {
        return localidadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("localidad", "id", id));
    }

    @Override
    public void create(LocalidadUpdateDTO dto) {
        if (localidadRepository.existsByCodigoPostal(dto.getCodigoPostal())) {
            throw new DuplicateResourceException("localidad", "codigoPostal", dto.getCodigoPostal());
        }
        Localidad localidad = LocalidadMapper.toEntity(dto);
        localidadRepository.save(localidad);
    }

    @Override
    public void update(LocalidadUpdateDTO dto) {
        if (localidadRepository.existsByCodigoPostalAndIdNot(dto.getCodigoPostal(), dto.getId())){
            throw new DuplicateResourceException("localidad", "codigoPostal", dto.getCodigoPostal());
        }
        Localidad localidad = localidadRepository.findById(dto.getId()).
                orElseThrow(() -> new ResourceNotFoundException("localidad", "id", dto.getId()));
        LocalidadMapper.copyToExistingEntity(dto, localidad);
        localidadRepository.save(localidad);
    }

    @Override
    public void delete(Long id) {
        if (!localidadRepository.existsById(id)) {
            throw new ResourceNotFoundException("localidad", "id", id);
        }
        localidadRepository.deleteById(id);
    }

    @Override
    public LocalidadDetailDTO getDetail(Long id) {
        Localidad localidad = localidadRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("localidad", "id", id));
        return LocalidadMapper.toDetailDTO(localidad);
    }

}
