package br.com.alura.screenmach.projeto;

import br.com.alura.screenmach.projeto.model.DadosSerie;
import br.com.alura.screenmach.projeto.service.ConsumoApi;
import br.com.alura.screenmach.projeto.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProjetoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        var consumoApi = new ConsumoApi();
        var json = consumoApi.obterDados("http://www.omdbapi.com/?t=gilmore+girls&Season=1&apikey=e825c9ec");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.oterDados(json, DadosSerie.class);
        System.out.println(dados);
    }
}
