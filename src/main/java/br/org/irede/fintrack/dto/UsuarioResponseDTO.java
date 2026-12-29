package br.org.irede.fintrack.dto;

import br.org.irede.fintrack.model.Transacao;
import br.org.irede.fintrack.model.Usuario;

import java.util.List;

public record UsuarioResponseDTO (Long id,
                                  String nome,
                                  String email,
                                  List<String> transacoes) {
    public static UsuarioResponseDTO de(Usuario u) {
        return new UsuarioResponseDTO(
                u.getId(),
                u.getNome(),
                u.getEmail(),
                u.getTransacoes().stream().map(Transacao::getTitulo).toList()
        );
    }
}
