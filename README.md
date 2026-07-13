# Projeto JPA - Carro, Marca e Acessorio

Projeto simples desenvolvido com **Java 17**, **JPA**, **Hibernate**, **Maven** e **PostgreSQL**, sem Spring Boot.

## Objetivo da tarefa

Construir um sistema Java com JPA usando tres entidades pequenas:

- `Marca`
- `Carro`
- `Acessorio`

O projeto demonstra as estrategias de relacionamento **One-to-One**, **One-to-Many** e **Many-to-Many**.
Tambem possui metodos simples de CRUD para cadastrar, buscar, atualizar e deletar registros.

## Relacionamentos utilizados

### One-to-Many

Uma `Marca` pode possuir varios `Carro`.

```java
@OneToMany(mappedBy = "marca")
private List<Carro> carros;
```

O lado de `Carro` usa `@ManyToOne` para apontar para a marca.

### One-to-One

Um `Carro` possui um unico acessorio principal.

```java
@OneToOne
private Acessorio acessorioPrincipal;
```

### Many-to-Many

Um `Carro` pode possuir varios acessorios e um `Acessorio` pode ser usado por varios carros.

```java
@ManyToMany
private Set<Acessorio> acessorios;
```

Esse relacionamento cria a tabela intermediaria `carro_acessorio`.

## Metodos CRUD

Os metodos ficam na classe `JpaRepository` e sao reutilizados por:

- `MarcaRepository`
- `CarroRepository`
- `AcessorioRepository`

Metodos disponiveis em cada repository:

```java
salvar(entidade);
cadastrar(entidade);
buscarPorId(id);
listarTodos();
atualizar(entidade);
deletar(id);
```

Exemplo de uso:

```java
MarcaRepository repository = new MarcaRepository(emf);

Marca marca = repository.salvar(new Marca("Toyota"));
Marca marcaSalva = repository.buscarPorId(marca.getId());

marcaSalva.setNome("Toyota Atualizada");
repository.atualizar(marcaSalva);

repository.deletar(marca.getId());
```

## Estrutura

```text
jpa-relacionamentos/
|-- src/main/java/br/com/jpa
|   |-- Main.java
|   |-- entity
|   |   |-- Acessorio.java
|   |   |-- Carro.java
|   |   `-- Marca.java
|   `-- repository
|       |-- AcessorioRepository.java
|       |-- CarroRepository.java
|       |-- JpaRepository.java
|       `-- MarcaRepository.java
|-- src/main/resources/META-INF
|   `-- persistence.xml
|-- src/test/java/br/com/jpa
|   `-- RelacionamentosJpaTest.java
|-- src/test/resources/META-INF
|   `-- persistence.xml
|-- docker-compose.yml
|-- Dockerfile
|-- pom.xml
`-- .gitignore
```

## Requisitos

- Java 17
- Maven 3.9+
- Docker e Docker Compose

## Como executar

### 1. Subir o PostgreSQL

```bash
docker compose up -d
```

O banco sera criado com estas configuracoes:

- Banco: `carros_db`
- Usuario: `postgres`
- Senha: `postgres`
- Porta: `5432`

### 2. Executar o projeto

```bash
mvn clean compile exec:java
```

O Hibernate cria ou atualiza automaticamente as tabelas e a classe `Main` cadastra uma marca, um carro e alguns acessorios.

### 3. Rodar os testes

```bash
mvn test
```

Os testes usam H2 em memoria para validar a persistencia dos relacionamentos sem depender do PostgreSQL.

### 4. Parar o banco

```bash
docker compose down
```

Para tambem remover os dados salvos:

```bash
docker compose down -v
```

## Observacao

O projeto usa `hibernate.hbm2ddl.auto=update` apenas para facilitar o estudo. Em projetos reais, normalmente sao usadas ferramentas de migracao como Flyway ou Liquibase.
