package br.org.irede.fintrack.exception;

public class TransacaoNaoEncontradaException extends RecursoNaoEncontradoException {
    public TransacaoNaoEncontradaException(Long id) {
        super("Transação: " + id + " não encontrada");
    }
}
