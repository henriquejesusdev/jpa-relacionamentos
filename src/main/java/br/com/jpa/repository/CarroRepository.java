package br.com.jpa.repository;

import br.com.jpa.entity.Carro;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class CarroRepository extends JpaRepository<Carro> {
    public CarroRepository(EntityManagerFactory emf) {
        super(emf, Carro.class);
    }

    public Carro salvar(Carro carro) {
        return super.salvar(carro);
    }

    public Carro cadastrar(Carro carro) {
        return super.cadastrar(carro);
    }

    public Carro buscarPorId(Long id) {
        return super.buscarPorId(id);
    }

    public List<Carro> listarTodos() {
        return super.listarTodos();
    }

    public Carro atualizar(Carro carro) {
        return super.atualizar(carro);
    }

    public void deletar(Long id) {
        super.deletar(id);
    }
}
