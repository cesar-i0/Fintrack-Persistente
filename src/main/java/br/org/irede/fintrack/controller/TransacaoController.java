package br.org.irede.fintrack.controller;

import br.org.irede.fintrack.dto.TransacaoRequestDTO;
import br.org.irede.fintrack.dto.TransacaoResponseDTO;
import br.org.irede.fintrack.exception.TransacaoNaoEncontradaException;
import br.org.irede.fintrack.exception.UsusarioNaoEncontradoException;
import br.org.irede.fintrack.model.Transacao;
import br.org.irede.fintrack.model.Usuario;
import br.org.irede.fintrack.repository.TransacaoRepository;
import br.org.irede.fintrack.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transacoes")
public class TransacaoController {

    private final TransacaoRepository transacaoRepository;
    private final UsuarioRepository usuarioRepository;

    public TransacaoController(TransacaoRepository transacaoRepository,  UsuarioRepository usuarioRepository) {
        this.transacaoRepository = transacaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<TransacaoResponseDTO> listar() {
        return transacaoRepository.findAll().stream().map(TransacaoResponseDTO::de).toList();
    }

    @GetMapping("/{id}")
    public TransacaoResponseDTO buscarPorId(@PathVariable Long id) {
        Transacao t = transacaoRepository.findById(id).orElseThrow(
                () -> new TransacaoNaoEncontradaException(id)
        );
        return TransacaoResponseDTO.de(t);
    }

    @PostMapping
    public ResponseEntity<TransacaoResponseDTO> criar(@Valid @RequestBody TransacaoRequestDTO dados,
                                           @RequestParam Long usuarioId) {
        Usuario dono = usuarioRepository.findById(usuarioId).orElseThrow(
                () -> new UsusarioNaoEncontradoException(usuarioId)
        );
        Transacao t  = new Transacao();
        dados.copiarPara(t);
        t.setUsuario(dono);
        Transacao salva = transacaoRepository.save(t);
        return ResponseEntity.status(HttpStatus.CREATED).body(TransacaoResponseDTO.de(salva));
    }

    @PutMapping("/{id}")
    public TransacaoResponseDTO atualizar(@PathVariable Long id, @Valid @RequestBody TransacaoRequestDTO dados) {
        Transacao t = transacaoRepository.findById(id).orElseThrow(
                () -> new TransacaoNaoEncontradaException(id)
        );
        dados.copiarPara(t);
        return TransacaoResponseDTO.de(transacaoRepository.save(t));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if(transacaoRepository.existsById(id)) {
            throw new TransacaoNaoEncontradaException(id);
        }
        transacaoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
