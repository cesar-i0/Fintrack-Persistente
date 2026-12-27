package br.org.irede.fintrack.repository;

import br.org.irede.fintrack.filter.TransacaoFiltro;
import br.org.irede.fintrack.model.Transacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TransacaoRepositoryCustom {
    Page<Transacao> buscarComFiltros(TransacaoFiltro filtro, Pageable pageable);
}
