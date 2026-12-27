package br.org.irede.fintrack;

import br.org.irede.fintrack.filter.TransacaoFiltro;
import br.org.irede.fintrack.model.Tipo;
import br.org.irede.fintrack.model.Transacao;
import br.org.irede.fintrack.model.Usuario;
import br.org.irede.fintrack.repository.TransacaoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@SpringBootApplication
public class FintrackApplication implements CommandLineRunner {

	// Injeção de dependência
	private final TransacaoRepository transacaoRepository;

	public FintrackApplication(TransacaoRepository transacaoRepository) {
		this.transacaoRepository = transacaoRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(FintrackApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Hello World! Spring Boot Application!");

		System.out.println("Todos os registros: ");
		for (Transacao t : transacaoRepository.findAll()) {
			System.out.println(t);
		}

		Usuario u1 = new Usuario();
		u1.setId(1L);
		Usuario u3 = new Usuario();
		u3.setId(3L);

		System.out.println("==================================================Todos os registros de: " + u1.getNome());
		for (Transacao t : transacaoRepository.findByUsuarioId(u1.getId())) {
			System.out.println(t);
		}

		System.out.println("==================================================Todos os registros de: " + u3.getNome());
		for (Transacao t : transacaoRepository.findByUsuarioIdAndTipo(u3.getId(), Tipo.DESPESA)) {
			System.out.println(t);
		}

		System.out.println("==================================================Listar por tipo");
		for(Object[] linha : transacaoRepository.contarPorTipo()){
			Tipo tipo = (Tipo) linha[0];
			Long total = (Long) linha[1];
			System.out.println(tipo + ": " + total);
		}

		// Buscar sem filtro
		TransacaoFiltro semFiltro = new TransacaoFiltro();
		Page<Transacao> r = transacaoRepository.buscarComFiltros(semFiltro, PageRequest.of(0, 4));
		showPage(r);

		// Busca por página 0 com 4 regiatros por página ordenado pelo título
		TransacaoFiltro filtro = new TransacaoFiltro();
		filtro.setUsuarioId(3L);
		Page<Transacao> r2 = transacaoRepository.buscarComFiltros(filtro, PageRequest.of(0, 4));
		showPage(r2);

	}

	public void showPage(Page<Transacao> page) {
		System.out.println("Página: " + (page.getNumber() + 1) + " de " + page.getTotalPages() + " | " +
				page.getTotalElements() + " transações no total");
		show(page.getContent());
	}

	public void show(List<Transacao> transacoes) {
		for (Transacao t : transacoes) {
			System.out.println("#" + t.getId() + " | " + t.getTitulo() + " | " + t.getValor() + " | " +
					t.getDescricao() + " | " + t.getTipo() + " | " + t.getData());
		}
	}

}
