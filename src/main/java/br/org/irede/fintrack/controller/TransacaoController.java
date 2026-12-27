package br.org.irede.fintrack.controller;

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
    public List<Transacao> listar() {
        return transacaoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Transacao buscarPorId(@PathVariable Long id) {
        return transacaoRepository.findById(id).orElseThrow();
    }

    @PostMapping
    public ResponseEntity<Transacao> criar(@Valid @RequestBody Transacao transacao, @RequestParam Long usuarioId) {
        Usuario dono = usuarioRepository.findById(usuarioId).orElseThrow();
        transacao.setUsuario(dono);
        Transacao salva = transacaoRepository.save(transacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public Transacao atualizar(@PathVariable Long id, @Valid @RequestBody Transacao dados) {
        Transacao transacao = transacaoRepository.findById(id).orElseThrow();
        transacao.setTitulo(dados.getTitulo());
        transacao.setValor(dados.getValor());
        transacao.setTipo(dados.getTipo());
        transacao.setDescricao(dados.getDescricao());
        transacao.setData(dados.getData());
        return transacaoRepository.save(transacao);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        transacaoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
