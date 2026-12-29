package br.org.irede.fintrack.service;

import br.org.irede.fintrack.dto.UsuarioRequestDTO;
import br.org.irede.fintrack.dto.UsuarioResponseDTO;
import br.org.irede.fintrack.exception.UsusarioNaoEncontradoException;
import br.org.irede.fintrack.model.Usuario;
import br.org.irede.fintrack.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAll().stream().map(UsuarioResponseDTO::de).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO buscarPorId(Long id){
        return UsuarioResponseDTO.de(buscarUsuario(id));
    }

    @Transactional
    public UsuarioResponseDTO criar(UsuarioRequestDTO dados) {
        Usuario u = new Usuario();
        dados.copiarPara(u);
        return UsuarioResponseDTO.de(usuarioRepository.save(u));
    }

    @Transactional
    public UsuarioResponseDTO atualizar(UsuarioRequestDTO dados, Long id) {
        Usuario u = buscarUsuario(id);
        dados.copiarPara(u);
        return UsuarioResponseDTO.de(usuarioRepository.save(u));
    }

    @Transactional
    public void deletar(Long id) {
        usuarioRepository.delete(buscarUsuario(id));
    }

    private Usuario buscarUsuario(Long id){
        Usuario u = usuarioRepository.findById(id).orElseThrow(
                () -> new UsusarioNaoEncontradoException(id)
        );
        return u;
    }

}
