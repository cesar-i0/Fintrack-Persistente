package br.org.irede.fintrack.service;

import br.org.irede.fintrack.dto.TransacaoRequestDTO;
import br.org.irede.fintrack.dto.TransacaoResponseDTO;
import br.org.irede.fintrack.exception.RegraNegocioException;
import br.org.irede.fintrack.exception.TransacaoNaoEncontradaException;
import br.org.irede.fintrack.exception.UsusarioNaoEncontradoException;
import br.org.irede.fintrack.filter.TransacaoFiltro;
import br.org.irede.fintrack.model.Transacao;
import br.org.irede.fintrack.model.Usuario;
import br.org.irede.fintrack.repository.TransacaoRepository;
import br.org.irede.fintrack.repository.UsuarioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
public class TransacaoService {

    private TransacaoRepository transacaoRepository;
    private UsuarioRepository usuarioRepository;

    public TransacaoService(TransacaoRepository transacaoRepository, UsuarioRepository usuarioRepository) {
        this.transacaoRepository = transacaoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public Page<TransacaoResponseDTO> listar(TransacaoFiltro filtro, Pageable pageable) {
        return transacaoRepository.buscarComFiltros(filtro, pageable).map(TransacaoResponseDTO::de);
    }

    @Transactional(readOnly = true)
    public List<TransacaoResponseDTO> listarPorUsuario(Long usuarioId) {
        if(!usuarioRepository.existsById(usuarioId)) {
            throw new UsusarioNaoEncontradoException(usuarioId);
        }
        return transacaoRepository.findByUsuarioId(usuarioId).stream().map(TransacaoResponseDTO::de).toList();
    }

    @Transactional(readOnly = true)
    public TransacaoResponseDTO buscarPorId(Long id) {
        return TransacaoResponseDTO.de(buscarTransacao(id));
    }

    @Transactional
    public TransacaoResponseDTO criar(TransacaoRequestDTO dados, Long usuarioId) {
        if (dados.dataTransacao() == null || dados.dataTransacao().isBefore(LocalDate.now())) {
            throw new RegraNegocioException("A data não pode ser nula ou estar no passado.");
        }
        Usuario dono = usuarioRepository.findById(usuarioId).orElseThrow(
                () -> new UsusarioNaoEncontradoException(usuarioId)
        );
        Transacao t  = new Transacao();
        dados.copiarPara(t);
        t.setUsuario(dono);
        Transacao salva = transacaoRepository.save(t);
        return TransacaoResponseDTO.de(salva);
    }

    @Transactional
    public TransacaoResponseDTO atualizar(TransacaoRequestDTO dados, Long id) {
         Transacao t = transacaoRepository.findById(id).orElseThrow(
                () -> new TransacaoNaoEncontradaException(id)
        );
        dados.copiarPara(t);
        return TransacaoResponseDTO.de(transacaoRepository.save(t));
    }

    @Transactional
    public TransacaoResponseDTO descricao(Long id, String dados) {
        Transacao t = buscarTransacao(id);
        t.setDescricao(dados);
        return TransacaoResponseDTO.de(transacaoRepository.save(t));
    }

    @Transactional
    public void deletar(Long id) {
        transacaoRepository.delete(buscarTransacao(id));
    }

    private Transacao buscarTransacao(Long id){
        Transacao t = transacaoRepository.findById(id).orElseThrow(
                () -> new TransacaoNaoEncontradaException(id)
        );
        return t;
    }

}
