package br.org.irede.fintrack.dto;

import br.org.irede.fintrack.model.Tipo;
import br.org.irede.fintrack.model.Transacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransacaoRequestDTO(@NotBlank(message="O título é obrigatório") @Size(max=100)String titulo,
                                  @NotNull(message = "A quantidade é obrigatória")
                                  @Positive(message = "A quantidade deve ser maior que zero") BigDecimal valor,
                                  @NotNull(message = "O tipo é obrigatório") Tipo tipo,
                                  String descricao,
                                  @NotNull(message = "A data de vencimento é obrigatória")
                                  LocalDate dataTransacao) {

    public void copiarPara(Transacao t){
        t.setTitulo(titulo);
        t.setValor(valor);
        t.setTipo(tipo);
        t.setDescricao(descricao);
        t.setData(dataTransacao);
    }

}
