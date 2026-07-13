package br.com.jpa.repository;

import br.com.jpa.entity.Marca;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class MarcaRepository extends JpaRepository<Marca> {
    public MarcaRepository(EntityManagerFactory emf) {
        super(emf, Marca.class);
    }

    public Marca salvar(Marca marca) {
        return super.salvar(marca);
    }

    public Marca cadastrar(Marca marca) {
        return super.cadastrar(marca);
    }

    public Marca buscarPorId(Long id) {
        return super.buscarPorId(id);
    }

    public List<Marca> listarTodos() {
        return super.listarTodos();
    }

    public Marca atualizar(Marca marca) {
        return super.atualizar(marca);
    }

    public void deletar(Long id) {
        super.deletar(id);
    }
}
