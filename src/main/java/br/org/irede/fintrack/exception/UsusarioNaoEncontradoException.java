package br.org.irede.fintrack.exception;

public class UsusarioNaoEncontradoException extends RecursoNaoEncontradoException {
    public UsusarioNaoEncontradoException(Long id) {
        super("Usuário " + id + " não encontrado");
    }
}
