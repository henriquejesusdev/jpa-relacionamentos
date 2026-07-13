package br.com.jpa;

import br.com.jpa.entity.Acessorio;
import br.com.jpa.entity.Carro;
import br.com.jpa.entity.Marca;
import br.com.jpa.repository.AcessorioRepository;
import br.com.jpa.repository.CarroRepository;
import br.com.jpa.repository.MarcaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class RelacionamentosJpaTest {
    private static EntityManagerFactory emf;

    @BeforeAll
    static void iniciarEntityManagerFactory() {
        emf = Persistence.createEntityManagerFactory("carrosTestPU");
    }

    @AfterAll
    static void fecharEntityManagerFactory() {
        if (emf != null) {
            emf.close();
        }
    }

    @Test
    void devePersistirMarcaComCarroEAcessorios() {
        EntityManager em = emf.createEntityManager();
        Long marcaId;

        try {
            em.getTransaction().begin();

            Marca marca = new Marca("Honda");
            Carro carro = new Carro("Civic");
            Acessorio multimidia = new Acessorio("Central multimidia");
            Acessorio sensor = new Acessorio("Sensor de estacionamento");
            Acessorio camera = new Acessorio("Camera de re");

            carro.setAcessorioPrincipal(multimidia);
            carro.adicionarAcessorio(sensor);
            carro.adicionarAcessorio(camera);
            marca.adicionarCarro(carro);

            em.persist(marca);
            em.getTransaction().commit();
            marcaId = marca.getId();
        } finally {
            em.close();
        }

        EntityManager consulta = emf.createEntityManager();
        try {
            Marca marcaSalva = consulta.find(Marca.class, marcaId);
            Carro carroSalvo = marcaSalva.getCarros().get(0);

            assertNotNull(marcaSalva.getId());
            assertEquals("Honda", marcaSalva.getNome());
            assertEquals(1, marcaSalva.getCarros().size());
            assertEquals("Civic", carroSalvo.getModelo());
            assertEquals("Central multimidia", carroSalvo.getAcessorioPrincipal().getNome());
            assertEquals(2, carroSalvo.getAcessorios().size());
        } finally {
            consulta.close();
        }
    }

    @Test
    void deveManterRelacionamentoManyToManyEntreCarrosEAcessorios() {
        EntityManager em = emf.createEntityManager();
        Long acessorioId;

        try {
            em.getTransaction().begin();

            Marca marca = new Marca("Toyota");
            Carro corolla = new Carro("Corolla");
            Carro yaris = new Carro("Yaris");
            Acessorio alarme = new Acessorio("Alarme");

            corolla.adicionarAcessorio(alarme);
            yaris.adicionarAcessorio(alarme);
            marca.adicionarCarro(corolla);
            marca.adicionarCarro(yaris);

            em.persist(marca);
            em.getTransaction().commit();
            acessorioId = alarme.getId();
        } finally {
            em.close();
        }

        EntityManager consulta = emf.createEntityManager();
        try {
            Long totalCarrosComAlarme = consulta.createQuery(
                "select count(c) from Carro c join c.acessorios a where a.id = :acessorioId",
                Long.class
            ).setParameter("acessorioId", acessorioId).getSingleResult();

            assertEquals(2, totalCarrosComAlarme);
        } finally {
            consulta.close();
        }
    }

    @Test
    void deveCadastrarBuscarAtualizarEDeletarMarca() {
        MarcaRepository marcaRepository = new MarcaRepository(emf);

        Marca marca = marcaRepository.salvar(new Marca("Volkswagen"));

        Marca marcaSalva = marcaRepository.buscarPorId(marca.getId());
        assertNotNull(marcaSalva);
        assertEquals("Volkswagen", marcaSalva.getNome());

        marcaSalva.setNome("Volkswagen Atualizada");
        marcaRepository.atualizar(marcaSalva);

        Marca marcaAtualizada = marcaRepository.buscarPorId(marca.getId());
        assertEquals("Volkswagen Atualizada", marcaAtualizada.getNome());

        marcaRepository.deletar(marca.getId());

        assertNull(marcaRepository.buscarPorId(marca.getId()));
    }

    @Test
    void deveSalvarBuscarAtualizarEDeletarAcessorio() {
        AcessorioRepository acessorioRepository = new AcessorioRepository(emf);

        Acessorio acessorio = acessorioRepository.salvar(new Acessorio("Roda de liga leve"));

        Acessorio acessorioSalvo = acessorioRepository.buscarPorId(acessorio.getId());
        assertNotNull(acessorioSalvo);
        assertEquals("Roda de liga leve", acessorioSalvo.getNome());

        acessorioSalvo.setNome("Roda esportiva");
        acessorioRepository.atualizar(acessorioSalvo);

        Acessorio acessorioAtualizado = acessorioRepository.buscarPorId(acessorio.getId());
        assertEquals("Roda esportiva", acessorioAtualizado.getNome());

        acessorioRepository.deletar(acessorio.getId());

        assertNull(acessorioRepository.buscarPorId(acessorio.getId()));
    }

    @Test
    void deveSalvarBuscarAtualizarEDeletarCarro() {
        MarcaRepository marcaRepository = new MarcaRepository(emf);
        CarroRepository carroRepository = new CarroRepository(emf);

        Marca marca = new Marca("Fiat");
        Carro carro = new Carro("Argo");
        marca.adicionarCarro(carro);
        marcaRepository.salvar(marca);

        Carro carroSalvo = carroRepository.buscarPorId(carro.getId());
        assertNotNull(carroSalvo);
        assertEquals("Argo", carroSalvo.getModelo());
        assertEquals("Fiat", carroSalvo.getMarca().getNome());

        carroSalvo.setModelo("Pulse");
        carroRepository.atualizar(carroSalvo);

        Carro carroAtualizado = carroRepository.buscarPorId(carro.getId());
        assertEquals("Pulse", carroAtualizado.getModelo());

        carroRepository.deletar(carro.getId());

        assertNull(carroRepository.buscarPorId(carro.getId()));
    }
}
