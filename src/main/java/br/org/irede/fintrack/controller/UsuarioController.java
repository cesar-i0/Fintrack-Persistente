package br.org.irede.fintrack.controller;

import br.org.irede.fintrack.dto.TransacaoRequestDTO;
import br.org.irede.fintrack.dto.TransacaoResponseDTO;
import br.org.irede.fintrack.dto.UsuarioRequestDTO;
import br.org.irede.fintrack.dto.UsuarioResponseDTO;
import br.org.irede.fintrack.service.TransacaoService;
import br.org.irede.fintrack.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final TransacaoService transacaoService;

    public UsuarioController(UsuarioService usuarioService, TransacaoService transacaoService) {
        this.usuarioService = usuarioService;
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public List<UsuarioResponseDTO> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO buscarPorId(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @GetMapping("/{usuarioId}/transacoes")
    public List<TransacaoResponseDTO> listarTransacoesPorUsuario(@PathVariable Long usuarioId) {
        return transacaoService.listarPorUsuario(usuarioId);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criar(@Valid @RequestBody UsuarioRequestDTO dados) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.criar(dados));
    }

    @PostMapping("/{usuarioId}/transacoes")
    public ResponseEntity<TransacaoResponseDTO> criarTransacao(
            @PathVariable Long usuarioId,
            @Valid @RequestBody TransacaoRequestDTO dados) {
        TransacaoResponseDTO criada = transacaoService.criar(dados, usuarioId);
        URI local = ServletUriComponentsBuilder.fromCurrentContextPath().path("/api/v1/transacoes/{id}")
                .buildAndExpand(criada.id()).toUri();
        return ResponseEntity.created(local).body(criada);
    }

    @PutMapping("/{id}")
    public UsuarioResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequestDTO dados) {
        return usuarioService.atualizar(dados,id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        usuarioService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
