package br.org.irede.fintrack.controller;

import br.org.irede.fintrack.dto.TransacaoDescricaoDTO;
import br.org.irede.fintrack.dto.TransacaoRequestDTO;
import br.org.irede.fintrack.dto.TransacaoResponseDTO;
import br.org.irede.fintrack.filter.TransacaoFiltro;
import br.org.irede.fintrack.repository.TransacaoRepository;
import br.org.irede.fintrack.repository.UsuarioRepository;
import br.org.irede.fintrack.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transacoes")
public class TransacaoController {

    private final TransacaoRepository transacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoRepository transacaoRepository,
                               UsuarioRepository usuarioRepository,
                               TransacaoService transacaoService) {
        this.transacaoRepository = transacaoRepository;
        this.usuarioRepository = usuarioRepository;
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public Page<TransacaoResponseDTO> listar(TransacaoFiltro filtro,
                                             @PageableDefault(size=10,sort="id") Pageable pageable) {
        return transacaoService.listar(filtro, pageable);
    }

    @GetMapping("/{id}")
    public TransacaoResponseDTO buscarPorId(@PathVariable Long id) {
        return  transacaoService.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<TransacaoResponseDTO> criar(
            @Valid @RequestBody TransacaoRequestDTO dados,
            @RequestParam Long usuarioId) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transacaoService.criar(dados, usuarioId));
    }

    @PutMapping("/{id}")
    public TransacaoResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody TransacaoRequestDTO dados) {
        return transacaoService.atualizar(dados,id);
    }

    @PatchMapping("/{id}")
    public TransacaoResponseDTO atualizarDescricao(@PathVariable Long id,
                                            @RequestBody TransacaoDescricaoDTO dados) {
        return transacaoService.descricao(id, dados.descricao());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        transacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
