package pt.example.produtosapi.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pt.example.produtosapi.model.Autor;
import pt.example.produtosapi.model.GeneroLivro;
import pt.example.produtosapi.model.Livro;
import pt.example.produtosapi.repository.AutorRepository;
import pt.example.produtosapi.repository.LivroRepository;

@Service
public class TansacaoService {

	private final AutorRepository autorRep;
	private final LivroRepository livroRep;
	public TansacaoService(AutorRepository autorRep, LivroRepository livroRep) {
		this.autorRep = autorRep;
		this.livroRep = livroRep;
	}
	
	@Transactional
	public void executar() {
		Autor a = new Autor();
		a.setNome("Ricardo");
		a.setNacionalidade("Portugues");
		a.setDataNascimento(LocalDate.of(1989, 12, 14));
		autorRep.saveAndFlush(a);
		
		Livro l = new Livro();
		l.setIsbn("560-20-5675-55");
		l.setDataPublicacao(LocalDate.of(2019, 1, 4));
		l.setPreco(BigDecimal.valueOf(20.3));
		l.setGenero(GeneroLivro.ROMANCE);
		l.setTitulo("A casa amarela");
		l.setAutor(a);
		livroRep.saveAndFlush(l);
		
		if ("Ricardo".equals(a.getNome()))
			throw new RuntimeException("erro"); // ocorre roolback, portanto o insert nao tem efeito
	}
	
	@Transactional
	public void atualizarSemSave() {
		var autor = autorRep.findById(UUID.fromString("26c5218c-ce10-4ec6-98b9-ea6f1f36c008")).get();
		autor.setDataNascimento(LocalDate.of(1983, 9, 27)); // alterar valor
		autor.setNome("Otavio Nascimento");
		//autorRep.save(a); não é necessário pq o autor está no estado managed.
	}
}
