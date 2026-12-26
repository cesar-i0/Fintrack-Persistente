package br.org.irede.fintrack.repository;

import br.org.irede.fintrack.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

}
