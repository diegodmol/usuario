package com.diegodmol.usuario.business;

import com.diegodmol.usuario.business.converter.UsuarioConverter;
import com.diegodmol.usuario.business.dto.UsuarioDTO;
import com.diegodmol.usuario.infrasctruture.entities.Usuario;
import com.diegodmol.usuario.infrasctruture.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;


    public UsuarioDTO salvarUsuario(UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
        return usuarioConverter.paraUsuarioDTO(usuarioRepository.save(usuario));
    }


}
