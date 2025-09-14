package com.example.catalog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.catalog.model.Filme;
import com.example.catalog.service.FilmeService;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class CatalogApplication {

	public static void main(String[] args) {
		SpringApplication.run(CatalogApplication.class, args);
	}

    @Bean
    CommandLineRunner initDatabase(FilmeService service) {
        return args -> {
            service.salvar(new Filme("Orgulho e Preconceito", "Joe Wright", "Romance clássico de Jane Austen.", 2005, "https://www.cafecomfilme.com.br/media/k2/items/cache/072395f6e5fd582895cb401f7d096651_XL.jpg?t=20200909_161814"));
            service.salvar(new Filme("Gladiador", "Ridley Scott", "Um general romano busca vingança.", 2000, "https://i.pinimg.com/originals/58/a6/2b/58a62bab474eef28d4f542d95656c00e.jpg"));
            service.salvar(new Filme("Mamma Mia", "Phyllida Lloyd", "Musical inspirado nas músicas do ABBA.", 2008, "https://tse4.mm.bing.net/th/id/OIP.OvqRkKpChtCgxXrN9cKPHgHaLI?r=0&cb=thfvnext&rs=1&pid=ImgDetMain&o=7&rm=3"));
            service.salvar(new Filme("Jurassic Park", "Steven Spielberg", "Parque com dinossauros clonados dá errado.", 1993, "https://m.media-amazon.com/images/I/91PPR5VVHeL._SL1500_.jpg"));
            service.salvar(new Filme("A Menina que Roubava Livros", "Brian Percival", "Uma menina encontra consolo nos livros durante a guerra.", 2013, "https://tse4.mm.bing.net/th/id/OIP.Z38DHL9QqRcvpyUQxNO32wHaHa?r=0&cb=thfvnext&rs=1&pid=ImgDetMain&o=7&rm=3"));
            service.salvar(new Filme("Capitão Phillips", "Paul Greengrass", "O sequestro de um navio americano por piratas.", 2013, "https://www.themoviedb.org/t/p/original/vjsEi2JytAT76qrtUHPIhXExZAm.jpg"));
            service.salvar(new Filme("Como Treinar Seu Dragão", "Dean DeBlois", "Um jovem vikings faz amizade com um dragão.", 2010, "https://br.web.img3.acsta.net/img/2c/59/2c5907be8f52c06b3cba679cd43d2ed7.jpg"));
            service.salvar(new Filme("Madagascar", "Eric Darnell", "Animais do zoológico escapam para a ilha de Madagascar.", 2005, "https://tse3.mm.bing.net/th/id/OIP.8YoSgypiTIJesRFG-F4ETQHaLH?r=0&cb=thfvnext&rs=1&pid=ImgDetMain&o=7&rm=3"));
            service.salvar(new Filme("Titanic", "James Cameron", "O trágico naufrágio do navio Titanic.", 1997, "https://tse4.mm.bing.net/th/id/OIP.q1CMo7_NmZX17M0b0isISgHaLH?r=0&cb=thfvnext&rs=1&pid=ImgDetMain&o=7&rm=3"));
            service.salvar(new Filme("Casamento do Meu Melhor Amigo", "P.J. Hogan", "Uma mulher tenta impedir o casamento de seu melhor amigo.", 1997, "https://tse3.mm.bing.net/th/id/OIP.g9-yBjbOzes6FghSEaBtUwHaKk?r=0&cb=thfvnext&rs=1&pid=ImgDetMain&o=7&rm=3"));


            System.out.println("🎬 Filmes iniciais: " + service.listarTodos().size());
        };
    }
}
