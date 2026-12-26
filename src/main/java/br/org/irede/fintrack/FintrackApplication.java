package br.org.irede.fintrack;

import br.org.irede.fintrack.model.Etiqueta;
import br.org.irede.fintrack.model.Tipo;
import br.org.irede.fintrack.model.Transacao;
import br.org.irede.fintrack.model.Usuario;
import br.org.irede.fintrack.repository.EtiquetaRepository;
import br.org.irede.fintrack.repository.TransacaoRepository;
import br.org.irede.fintrack.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.time.LocalDate;

@SpringBootApplication
public class FintrackApplication implements CommandLineRunner {

	// Injeção de dependência
	private final TransacaoRepository transacaoRepository;
	private final UsuarioRepository usuarioRepository;
	private final EtiquetaRepository etiquetaRepository;

	public FintrackApplication(TransacaoRepository transacaoRepository, UsuarioRepository usuarioRepository,
		   EtiquetaRepository etiquetaRepository) {
		this.transacaoRepository = transacaoRepository;
		this.usuarioRepository = usuarioRepository;
		this.etiquetaRepository = etiquetaRepository;

	}

	public static void main(String[] args) {
		SpringApplication.run(FintrackApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Hello World! Spring Boot Application!");

		Etiqueta mercado = etiquetaRepository.save(new Etiqueta("Mercado"));
		Etiqueta restaurantes = etiquetaRepository.save(new Etiqueta("Restaurantes"));
		Etiqueta estudos = etiquetaRepository.save(new Etiqueta("Estudos"));

		Usuario u1 = new Usuario("Cesário Porto Magalhães","cesario@gmail.com","135798642");
		Usuario u2 = new Usuario("Maria do Rosario da Silva","rosario@gmail.com","135798642");

		usuarioRepository.save(u1);
		usuarioRepository.save(u2);

		Transacao t1 = new Transacao("Pagamento de Trabalho",BigDecimal.valueOf(780.67), Tipo.RECEITA,
		"Trabalho feito na casa do Jonas", LocalDate.now());
		t1.addEtiqueta(estudos);
		u1.addTransacao(t1);
		Transacao t2 = new Transacao("Mercantil Onofre",BigDecimal.valueOf(122.76), Tipo.DESPESA,
		"", LocalDate.now());
		t2.addEtiqueta(mercado);
		u2.addTransacao(t2);

		transacaoRepository.save(t1);
		transacaoRepository.save(t2);

		Usuario u3 = new Usuario("Leonardo","leo@gmail.com","123456");
		Transacao t3 = new Transacao("Compra no Heleno", BigDecimal.valueOf(56.89), Tipo.DESPESA,
				"", LocalDate.now());
		t3.addEtiqueta(mercado);
		u3.addTransacao(t3);

		Transacao t4 = new Transacao("Compra de curso", BigDecimal.valueOf(129.90), Tipo.DESPESA,
				"", LocalDate.now());
		t4.addEtiqueta(estudos);
		u3.addTransacao(t4);

		usuarioRepository.save(u3);

		usuarioRepository.delete(u3);

		System.out.println("Todos os registros: ");
		for (Transacao t : transacaoRepository.findAll()) {
			System.out.println(t);
		}
	}
}
