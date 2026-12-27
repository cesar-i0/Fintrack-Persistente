package br.org.irede.fintrack.config;

import br.org.irede.fintrack.model.Etiqueta;
import br.org.irede.fintrack.model.Tipo;
import br.org.irede.fintrack.model.Transacao;
import br.org.irede.fintrack.model.Usuario;
import br.org.irede.fintrack.repository.EtiquetaRepository;
import br.org.irede.fintrack.repository.TransacaoRepository;
import br.org.irede.fintrack.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class CargaInicial implements CommandLineRunner {

    private final TransacaoRepository transacaoRepository;
	private final UsuarioRepository usuarioRepository;
	private final EtiquetaRepository etiquetaRepository;

    public CargaInicial(TransacaoRepository transacaoRepository, UsuarioRepository usuarioRepository, EtiquetaRepository etiquetaRepository) {
        this.transacaoRepository = transacaoRepository;
        this.usuarioRepository = usuarioRepository;
        this.etiquetaRepository = etiquetaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Etiqueta mercado = etiquetaRepository.save(new Etiqueta("Mercado"));
		Etiqueta restaurantes = etiquetaRepository.save(new Etiqueta("Restaurantes"));
		Etiqueta estudos = etiquetaRepository.save(new Etiqueta("Estudos"));
		Etiqueta transporte = etiquetaRepository.save(new Etiqueta("Transporte"));
		Etiqueta saude = etiquetaRepository.save(new Etiqueta("Saúde"));

		Usuario u1 = usuarioRepository.save(new Usuario("Cesário Porto Magalhães", "cesario@gmail.com", "135798642"));
		Usuario u2 = usuarioRepository.save(new Usuario("Maria do Rosario da Silva", "rosario@gmail.com", "135798642"));
		Usuario u3 = usuarioRepository.save(new Usuario("Leonardo", "leo@gmail.com", "123456"));
		Usuario u4 = usuarioRepository.save(new Usuario("Cauã Almeida", "caua@gmail.com", "987654321"));
		Usuario u5 = usuarioRepository.save(new Usuario("Noemi Ferreira", "noemi@gmail.com", "456789123"));

		// Usuário 1 (3 transações)
		Transacao t1 = new Transacao("Pagamento de Trabalho", BigDecimal.valueOf(780.67), Tipo.RECEITA,
				"Trabalho feito na casa do Jonas", LocalDate.now().minusDays(10));
		t1.addEtiqueta(estudos);
		u1.addTransacao(t1);

		Transacao t2 = new Transacao("Curso Spring Boot", BigDecimal.valueOf(129.90), Tipo.DESPESA,
				"Material complementar", LocalDate.now().minusDays(8));
		t2.addEtiqueta(estudos);
		u1.addTransacao(t2);

		Transacao t3 = new Transacao("Passagem Intermunicipal", BigDecimal.valueOf(48.50), Tipo.DESPESA,
				"Deslocamento acadêmico", LocalDate.now().minusDays(6));
		t3.addEtiqueta(transporte);
		u1.addTransacao(t3);

		// Usuário 2 (3 transações)
		Transacao t4 = new Transacao("Mercantil Onofre", BigDecimal.valueOf(122.76), Tipo.DESPESA,
				"Compras do mês", LocalDate.now().minusDays(9));
		t4.addEtiqueta(mercado);
		u2.addTransacao(t4);

		Transacao t5 = new Transacao("Farmácia Central", BigDecimal.valueOf(84.30), Tipo.DESPESA,
				"", LocalDate.now().minusDays(5));
		t5.addEtiqueta(saude);
		u2.addTransacao(t5);

		Transacao t6 = new Transacao("Aposentadoria", BigDecimal.valueOf(1850.00), Tipo.RECEITA,
				"Crédito mensal", LocalDate.now().minusDays(3));
		t6.addEtiqueta(mercado);
		u2.addTransacao(t6);

		// Usuário 3 (3 transações)
		Transacao t7 = new Transacao("Compra no Heleno", BigDecimal.valueOf(56.89), Tipo.DESPESA,
				"", LocalDate.now().minusDays(7));
		t7.addEtiqueta(mercado);
		u3.addTransacao(t7);

		Transacao t8 = new Transacao("Compra de curso", BigDecimal.valueOf(129.90), Tipo.DESPESA,
				"", LocalDate.now().minusDays(4));
		t8.addEtiqueta(estudos);
		u3.addTransacao(t8);

		Transacao t9 = new Transacao("Jantar Restaurante", BigDecimal.valueOf(92.00), Tipo.DESPESA,
				"Encontro com amigos", LocalDate.now().minusDays(2));
		t9.addEtiqueta(restaurantes);
		u3.addTransacao(t9);

		// Usuário 4 (3 transações)
		Transacao t10 = new Transacao("Freelance Frontend", BigDecimal.valueOf(1200.00), Tipo.RECEITA,
				"Landing page", LocalDate.now().minusDays(12));
		t10.addEtiqueta(estudos);
		u4.addTransacao(t10);

		Transacao t11 = new Transacao("Lanche Pós-Aula", BigDecimal.valueOf(34.50), Tipo.DESPESA,
				"", LocalDate.now().minusDays(5));
		t11.addEtiqueta(restaurantes);
		u4.addTransacao(t11);

		Transacao t12 = new Transacao("Combustível", BigDecimal.valueOf(150.00), Tipo.DESPESA,
				"Abastecimento semanal", LocalDate.now().minusDays(1));
		t12.addEtiqueta(transporte);
		u4.addTransacao(t12);

		// Usuário 5 (3 transações)
		Transacao t13 = new Transacao("Monitoria / Bolsa", BigDecimal.valueOf(650.00), Tipo.RECEITA,
				"Projeto acadêmico", LocalDate.now().minusDays(11));
		t13.addEtiqueta(estudos);
		u5.addTransacao(t13);

		Transacao t14 = new Transacao("Supermercado São Geraldo", BigDecimal.valueOf(215.40), Tipo.DESPESA,
				"Feira da semana", LocalDate.now().minusDays(4));
		t14.addEtiqueta(mercado);
		u5.addTransacao(t14);

		Transacao t15 = new Transacao("Consulta Odontológica", BigDecimal.valueOf(180.00), Tipo.DESPESA,
				"Retorno de rotina", LocalDate.now());
		t15.addEtiqueta(saude);
		u5.addTransacao(t15);

		usuarioRepository.save(u1);
		usuarioRepository.save(u2);
		usuarioRepository.save(u3);
		usuarioRepository.save(u4);
		usuarioRepository.save(u5);
    }
}
