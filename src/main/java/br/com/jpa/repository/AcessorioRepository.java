package br.com.jpa.repository;

import br.com.jpa.entity.Acessorio;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class AcessorioRepository extends JpaRepository<Acessorio> {
    public AcessorioRepository(EntityManagerFactory emf) {
        super(emf, Acessorio.class);
    }

    public Acessorio salvar(Acessorio acessorio) {
        return super.salvar(acessorio);
    }

    public Acessorio cadastrar(Acessorio acessorio) {
        return super.cadastrar(acessorio);
    }

    public Acessorio buscarPorId(Long id) {
        return super.buscarPorId(id);
    }

    public List<Acessorio> listarTodos() {
        return super.listarTodos();
    }

    public Acessorio atualizar(Acessorio acessorio) {
        return super.atualizar(acessorio);
    }

    public void deletar(Long id) {
        super.deletar(id);
    }
}
