package br.org.irede.fintrack.repository;

import br.org.irede.fintrack.filter.TransacaoFiltro;
import br.org.irede.fintrack.model.Transacao;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.ArrayList;
import java.util.List;

public class TransacaoRepositoryCustomImpl implements TransacaoRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Page<Transacao> buscarComFiltros(TransacaoFiltro filtro, Pageable pageable) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        // Consulta de dados da página
        CriteriaQuery<Transacao> cq = cb.createQuery(Transacao.class);
        Root<Transacao> transacao = cq.from(Transacao.class);
        cq.select(transacao);
        cq.where(montarCondicoes(cb, transacao, filtro));
        cq.orderBy(montarOrdenacao(cb, transacao, pageable.getSort()));

        TypedQuery<Transacao> query = em.createQuery(cq);
        query.setFirstResult((int) pageable.getOffset());
        query.setMaxResults(pageable.getPageSize());
        List<Transacao> conteudo = query.getResultList();

        // Contagem: mesmos filtros, sem ordenação e sem paginação
        CriteriaQuery<Long> contagem = cb.createQuery(Long.class);
        Root<Transacao> transacaoContada = contagem.from(Transacao.class);
        contagem.select(cb.count(transacaoContada));
        contagem.where(montarCondicoes(cb, transacaoContada, filtro));
        Long total = em.createQuery(contagem).getSingleResult();

        return new PageImpl<>(conteudo, pageable, total);

    }

    private Predicate[] montarCondicoes(CriteriaBuilder cb, Root<Transacao> transacao, TransacaoFiltro filtro) {
        List<Predicate> condicoes = new ArrayList<>();
        if (filtro.getTipo() != null) {
            condicoes.add(cb.equal(transacao.get("tipo"), filtro.getTipo()));
        }
        if (filtro.getValor() != null) {
            condicoes.add(cb.equal(transacao.get("valor"), filtro.getValor()));
        }
        if(filtro.getDataTransacao() != null) {
            condicoes.add(cb.equal(transacao.get("dataTransacao"), filtro.getDataTransacao()));
        }
        if(filtro.getUsuarioId() != null) {
            condicoes.add(cb.equal(transacao.get("id"), filtro.getUsuarioId()));
        }
        if(filtro.getTitulo() != null) {
            condicoes.add(cb.equal(transacao.get("titulo"), filtro.getTitulo()));
        }
        return condicoes.toArray(new Predicate[0]);
    }

    private List<Order> montarOrdenacao(CriteriaBuilder cb, Root<Transacao> transacao, Sort sort) {
        List<Order> ordens = new ArrayList<>();
        for (Sort.Order ordem : sort) {
            if (ordem.isAscending()) {
                ordens.add(cb.asc(transacao.get(ordem.getProperty())));
            }
            else{
                ordens.add(cb.desc(transacao.get(ordem.getProperty())));
            }
        }
        // Sem ordenação pedida, ordena por id para a página ser sempre a mesma
        if (ordens.isEmpty()) {
            ordens.add(cb.asc(transacao.get("id")));
        }
        return ordens;
    }
}
