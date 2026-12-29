package br.org.irede.fintrack.dto;

import br.org.irede.fintrack.model.Etiqueta;
import br.org.irede.fintrack.model.Tipo;
import br.org.irede.fintrack.model.Transacao;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record TransacaoResponseDTO(Long id,
                                   String titulo,
                                   BigDecimal valor,
                                   String descricao,
                                   Tipo tipo,
                                   LocalDate dataTransacao,
                                   Long usuarioId,
                                   List<String> etiquetas) {
    public static TransacaoResponseDTO de(Transacao t) {
        return new TransacaoResponseDTO(
                t.getId(),
                t.getTitulo(),
                t.getValor(),
                t.getDescricao(),
                t.getTipo(),
                t.getData(),
                t.getUsuario().getId(),
                t.getEtiquetas().stream()
                        .map(Etiqueta::getNome).sorted().toList()
        );
    }
}
