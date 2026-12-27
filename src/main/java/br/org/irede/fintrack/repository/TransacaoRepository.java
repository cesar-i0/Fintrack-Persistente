package br.org.irede.fintrack.repository;

import br.org.irede.fintrack.model.Tipo;
import br.org.irede.fintrack.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransacaoRepository extends JpaRepository<Transacao, Long>, TransacaoRepositoryCustom {

    @Query("SELECT t FROM Transacao t WHERE t.usuario.id = :usuarioId ORDER BY t.id")
    List<Transacao> findByUsuarioId(@Param("usuarioId") Long usuarioId);

    @Query("SELECT t FROM Transacao t WHERE t.usuario.id = :usuarioId AND t.tipo = :tipo ORDER BY t.id")
    List<Transacao> findByUsuarioIdAndTipo(@Param("usuarioId") Long usuarioId, @Param("tipo") Tipo tipo);

    @Query("SELECT t.tipo, COUNT(t) FROM Transacao t GROUP BY t.tipo ORDER BY t.tipo")
    List<Object[]> contarPorTipo();

}
