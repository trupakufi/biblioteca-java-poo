# 📚 Biblioteca Java — Sistema de Gestão de Livros (POO + Camadas + JDBC)

Este projeto é um **mini–sistema de gestão de biblioteca**, implementado em **Java**, aplicando conceitos sólidos de **Programação Orientada a Objetos**, arquitetura em **camadas**, **repositórios múltiplos** (Memória e MySQL) e um **menu de consola** totalmente funcional.

## O objetivo é servir como um exemplo completo e extensível para estudos, onboarding de novos desenvolvedores e demonstração para stakeholders.

# 🏗️ Arquitetura Geral

A arquitetura foi pensada para ser:

- **Modular**
- **Extensível**
- **Testável**
- fácil de trocar implementações internas (ex: memória ↔ MySQL)

A aplicação usa o padrão **Ports & Adapters (Hexagonal Architecture)** em formato simplificado:

```
core (regra de negócio)
└─ entidades
└─ serviços (lógica)
└─ interfaces de repositório

adapters
└─ memory (implementações em memória)
└─ mysql (implementações MySQL - JDBC)

main
└─ Entradas do sistema (Console, Testes, etc)
```

---

# 📁 Estrutura do Projeto (explicada)

```
BIBLIOTECA-JAVA-POO/
│
├── adapters/
│   ├── memory/                # Repositórios em memória (ArrayList)
│   │   ├── memory_book_repository.java
│   │   ├── memory_loan_repository.java
│   │   └── memory_user_repository.java
│   │
│   └── mysql/                 # Repositórios MySQL (via JDBC)
│       ├── initial_statement.sql  # Script de criação das tabelas
│       ├── mysql_book_repository.java
│       ├── mysql_loan_repository.java
│       └── mysql_user_repository.java
│
├── core/
│   ├── book.java              # Entidade Book
│   ├── loan.java              # Entidade Loan
│   ├── person.java            # Classe-base (Herança)
│   ├── user.java              # Entidade User (herda Person)
│   ├── user_from_person.java  # Demonstração de polimorfismo
│   │
│   └── repositories/
│       ├── book_repository.java
│       ├── loan_repository.java
│       └── user_repository.java
│
├── services/
│   ├── book_service.java
│   ├── loan_service.java
│   └── user_service.java
│
├── library.java               # Biblioteca usando repositórios em memória
├── library_mysql.java         # Biblioteca usando repositórios MySQL
│
├── main_console.java          # Menu em consola (modo memória)
├── main_mysql.java            # Menu em consola (modo MySQL)
└── main_test.java             # Testes básicos / entrada alternativa
```

---

# 🧠 Conceitos de POO utilizados

Este projeto demonstra vários pilares de Programação Orientada a Objetos:

### ✔️ 1. **Encapsulamento**

Todas as classes possuem atributos `private` e getters/setters controlados.

### ✔️ 2. **Herança**

A classe:

```
Person → User
```

`User` herda atributos comuns e pode ser utilizada de forma polimórfica.

### ✔️ 3. **Polimorfismo**

A classe `UserFromPerson` ilustra como um `Person` pode ser tratado como um `User` em certas situações.

### ✔️ 4. **Abstração**

Os repositórios são definidos como interfaces no core:

- `BookRepository`
- `UserRepository`
- `LoanRepository`

Serviços recebem uma interface — **não sabem** se usam MySQL ou Memória.

### ✔️ 5. **Separação de Responsabilidades**

- **Entidades** (core) → apenas dados e comportamento intrínseco.
- **Repositórios** → persistência.
- **Serviços** → regras de negócio.
- **Library** → orquestração.
- **Main** → interface com o utilizador.

---

# 🧩 Funcionamento do Sistema

## 1️⃣ Entidades (Camada CORE)

### **Book**

- title
- author
- isbn
- copies

### **User**

- name
- idNumber
- borrowLimit

### **Loan**

- user
- book
- active (boolean)
- timestamps

---

## 2️⃣ Repositórios

São interfaces no core:

```java
public interface BookRepository {
    Book save(Book book);
    boolean delete(String isbn);
    Book findByIsbn(String isbn);
    List<Book> findAll();
}
```

E possuem 2 implementações:

### **Em memória**

- Usa `ArrayList`
- Ideal para testes ou ambientes locais

### **MySQL (JDBC)**

- Usa SQL real
- Persistência permanente

---

## 3️⃣ Serviços

Os services implementam a lógica da aplicação:

- **Registo de livros e utilizadores**
- **Edição e remoção**
- **Gestão de empréstimos**
- **Validação de dados**
- **Regras de limite de empréstimos**
- **Verificação de disponibilidade do livro**

Cada service recebe _qualquer_ implementação de repositório.

---

## 4️⃣ Library / LibraryMySQL

A classe **Library** reúne tudo:

- Cria repositórios
- Inicializa services
- Fornece métodos de alto nível
- Usada no menu de consola

Existem duas versões:

### `library.java`

Usa repositórios **em memória**

### `library_mysql.java`

Usa repositórios **MySQL**

---

## 5️⃣ Menu de Consola

Existem duas opções:

### **main_console.java**

→ Usa armazenamento em memória
→ Ideal para testes rápidos

### **main_mysql.java**

→ Conecta ao banco MySQL
→ Repositórios reais via JDBC
→ Menu permite:

- Adicionar livros
- Listar
- Editar
- Remover
- Registrar usuários
- Emprestar livros
- Devolver livros
- Ver empréstimos ativos
- Ver histórico

---

# 🗄️ Banco de Dados (MySQL)

O arquivo:

```
adapters/mysql/initial_statement.sql
```

Cria as tabelas:

- books
- users
- loans

E inclui registros predefinidos para testes.

---

# ▶️ Como Rodar o Projeto

## ✔️ 1. Compilar tudo

```bash
javac **/*.java
```

## ✔️ 2. Executar o modo **memória**

```bash
java main_console
```

## ✔️ 3. Executar o modo **MySQL**

1. Configurar credenciais no `main_mysql.java`
2. Garantir que o MySQL está ligado
3. Executar:

```bash
java main_mysql
```

---

# 🧱 Como Estender o Projeto

Novos desenvolvedores podem facilmente:

### ✔️ Adicionar nova entidade

Criar nova classe no core e o repositório/interface.

### ✔️ Criar nova implementação de repositório

Adicionar em `adapters/` sem tocar no core.

### ✔️ Criar novos serviços

Aplicar regras de negócio isoladas.

### ✔️ Integração com REST (Spring Boot)

Substituir o console por um controller REST.

### ✔️ Persistência alternativa

- MongoDB
- PostgreSQL
- JSON Files

A arquitetura é desenhada para permitir isso sem quebrar nada.

---

# 🧾 Conclusão

Este projeto oferece:

- Arquitetura limpa e modular
- Demonstração completa de POO
- Persistência múltipla (memória + MySQL)
- Menu funcional para testes
- Fácil expansão
- Perfeito para ensino e demonstração
