package br.org.irede.fintrack.exception;

import java.time.Instant;
import java.util.List;

public record ErroResponse(Instant timestamp, int status, String erro, String message, String caminho,
                           List<String> detalhes) {

}
