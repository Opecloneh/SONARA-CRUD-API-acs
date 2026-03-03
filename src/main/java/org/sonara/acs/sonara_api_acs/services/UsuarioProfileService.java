package org.sonara.acs.sonara_api_acs.services;

import org.sonara.acs.sonara_api_acs.dtos.UsuarioProfileDTO;
import org.sonara.acs.sonara_api_acs.dtos.UsuarioProfilePatchDTO;
import org.springframework.web.multipart.MultipartFile;

public interface UsuarioProfileService {
    UsuarioProfileDTO getFormByEmail(String email);
    void updateProfile(String email, UsuarioProfilePatchDTO patchDTO, MultipartFile profileImageFile);
}