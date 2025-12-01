package app;

import app.core.Book;
import app.core.User;
import app.core.Loan;
import app.core.Person;

import app.adapters.memory.MemoryBookRepository;
import app.adapters.memory.MemoryUserRepository;
import app.adapters.memory.MemoryLoanRepository;

import app.services.BookService;
import app.services.UserService;
import app.services.LoanService;

import java.util.Scanner;
import java.util.List;


public class MainConsole {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Biblioteca ===");
            System.out.println("1. Registrar Livro");
            System.out.println("2. Registrar Usuário");
            System.out.println("3. Listar Livros");
            System.out.println("4. Listar Usuários");
            System.out.println("5. Emprestar Livro");
            System.out.println("6. Devolver Livro");
            System.out.println("7. Listar Empréstimos");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            String option = sc.nextLine().trim();

            switch (option) {
                case "1":
                    System.out.print("Título: ");
                    String title = sc.nextLine().trim();
                    if (title.isEmpty()) {
                        System.out.println("Erro: título não pode estar vazio.");
                        break;
                    }

                    System.out.print("Autor: ");
                    String author = sc.nextLine().trim();
                    if (author.isEmpty()) {
                        System.out.println("Erro: autor não pode estar vazio.");
                        break;
                    }

                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine().trim();
                    if (isbn.isEmpty()) {
                        System.out.println("Erro: ISBN não pode estar vazio.");
                        break;
                    }

                    System.out.print("Número de cópias: ");
                    int copies;
                    try {
                        copies = Integer.parseInt(sc.nextLine().trim());
                        if (copies < 1) {
                            System.out.println("Erro: número de cópias deve ser positivo.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: número de cópias inválido.");
                        break;
                    }

                    library.registerBook(title, author, isbn, copies);
                    System.out.println("Livro registrado com sucesso!");
                    break;

                case "2":
                    System.out.print("Nome: ");
                    String name = sc.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Erro: nome não pode estar vazio.");
                        break;
                    }

                    System.out.print("ID do usuário: ");
                    String userId = sc.nextLine().trim();
                    if (userId.isEmpty()) {
                        System.out.println("Erro: ID do usuário não pode estar vazio.");
                        break;
                    }

                    System.out.print("Limite de livros: ");
                    int limit;
                    try {
                        limit = Integer.parseInt(sc.nextLine().trim());
                        if (limit < 1) {
                            System.out.println("Erro: limite de livros deve ser positivo.");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Erro: limite de livros inválido.");
                        break;
                    }

                    library.registerUser(name, userId, limit);
                    System.out.println("Usuário registrado com sucesso!");
                    break;

                case "3":
                    System.out.println("\n--- Livros ---");
                    library.listAllBooks();
                    break;

                case "4":
                    System.out.println("\n--- Usuários ---");
                    library.listAllUsers();
                    break;

                case "5":
                    System.out.print("ID do usuário: ");
                    String borrowUserId = sc.nextLine().trim();
                    if (borrowUserId.isEmpty()) {
                        System.out.println("Erro: ID do usuário não pode estar vazio.");
                        break;
                    }

                    System.out.print("ISBN do livro: ");
                    String borrowIsbn = sc.nextLine().trim();
                    if (borrowIsbn.isEmpty()) {
                        System.out.println("Erro: ISBN não pode estar vazio.");
                        break;
                    }

                    Loan loan = library.borrowBook(borrowUserId, borrowIsbn);
                    if (loan != null) {
                        System.out.println("Empréstimo realizado com sucesso!");
                    } else {
                        // Mensagens detalhadas
                        User user = library.getUserService().findById(borrowUserId);
                        Book book = library.getBookService().findByIsbn(borrowIsbn);
                        if (user == null) {
                            System.out.println("Erro: usuário não encontrado.");
                        } else if (book == null) {
                            System.out.println("Erro: livro não encontrado.");
                        } else if (library.getLoanService().getActiveLoans().stream()
                                .filter(l -> l.getUser().getIdNumber().equals(user.getIdNumber()))
                                .count() >= user.getBorrowLimit()) {
                            System.out.println("Erro: usuário atingiu o limite de empréstimos.");
                        } else if (book.getCopies() <= 0) {
                            System.out.println("Erro: não há cópias disponíveis deste livro.");
                        } else {
                            System.out.println("Erro: não foi possível realizar o empréstimo.");
                        }
                    }
                    break;

                case "6":
                    System.out.print("ID do usuário: ");
                    String returnUserId = sc.nextLine().trim();
                    System.out.print("ISBN do livro: ");
                    String returnIsbn = sc.nextLine().trim();

                    if (returnUserId.isEmpty() || returnIsbn.isEmpty()) {
                        System.out.println("Erro: ID do usuário e ISBN do livro não podem estar vazios.");
                        break;
                    }

                    // Buscar empréstimo ativo correspondente
                    List<Loan> activeLoans = library.getLoanService().getActiveLoans();
                    Loan toReturn = null;
                    for (Loan l : activeLoans) {
                        if (l.getUser().getIdNumber().equals(returnUserId) &&
                            l.getBook().getIsbn().equals(returnIsbn)) {
                            toReturn = l;
                            break;
                        }
                    }

                    if (toReturn != null && library.returnBook(toReturn)) {
                        System.out.println("Livro devolvido com sucesso!");
                    } else {
                        System.out.println("Erro: empréstimo não encontrado ou já devolvido.");
                    }
                    break;

                case "7":
                    System.out.println("\n--- Empréstimos ---");
                    library.listAllLoans();
                    break;

                case "0":
                    running = false;
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida! Escolha um número entre 0 e 7.");
            }
        }

        sc.close();
    }
}
