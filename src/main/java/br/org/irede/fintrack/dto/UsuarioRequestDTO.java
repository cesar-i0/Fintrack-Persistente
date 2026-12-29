package br.org.irede.fintrack.dto;

import br.org.irede.fintrack.model.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(@NotBlank String nome,
                                @NotBlank @Email String email,
                                @NotBlank @Size(min=6, message="A senha deve ter ao menos 6 caracteres") String senha) {

    public void copiarPara(Usuario u){
        u.setNome(nome);
        u.setEmail(email);
        u.setSenha(senha);
    }

}
