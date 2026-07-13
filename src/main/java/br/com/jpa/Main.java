package br.com.jpa;

import br.com.jpa.entity.Acessorio;
import br.com.jpa.entity.Carro;
import br.com.jpa.entity.Marca;
import br.com.jpa.repository.MarcaRepository;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("carrosPU");
        MarcaRepository marcaRepository = new MarcaRepository(emf);

        try {
            Marca marca = new Marca("Toyota");
            Carro carro = new Carro("Corolla");

            Acessorio multimidia = new Acessorio("Central multimidia");
            Acessorio sensor = new Acessorio("Sensor de estacionamento");
            Acessorio camera = new Acessorio("Camera de re");

            carro.setAcessorioPrincipal(multimidia); // One-to-One
            carro.adicionarAcessorio(sensor);        // Many-to-Many
            carro.adicionarAcessorio(camera);        // Many-to-Many
            marca.adicionarCarro(carro);             // One-to-Many

            marcaRepository.salvar(marca);

            Marca marcaSalva = marcaRepository.buscarPorId(marca.getId());
            marcaSalva.setNome("Toyota Atualizada");
            marcaRepository.atualizar(marcaSalva);

            System.out.println("Dados cadastrados com sucesso!");
        } finally {
            emf.close();
        }
    }
}
