package app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.util.Scanner;
import java.util.List;

import app.core.Loan;
import app.core.Book;
import app.core.User;

public class MainMySQL {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/biblioteca-instic";
        String user = "root";
        String password = "instic";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Scanner scanner = new Scanner(System.in)) {

            LibraryMySQL library = new LibraryMySQL(conn);
            int option;

            do {
                System.out.println("\n=== Menu Biblioteca ===");
                System.out.println("1. Listar todos os livros");
                System.out.println("2. Adicionar livro");
                System.out.println("3. Atualizar livro");
                System.out.println("4. Remover livro");
                System.out.println("5. Listar todos os usuários");
                System.out.println("6. Adicionar usuário");
                System.out.println("7. Atualizar usuário");
                System.out.println("8. Remover usuário");
                System.out.println("9. Efetuar empréstimo");
                System.out.println("10. Devolver livro");
                System.out.println("11. Listar todos os empréstimos");
                System.out.println("0. Sair");
                System.out.print("Escolha uma opção: ");

                option = Integer.parseInt(scanner.nextLine());

                switch (option) {
                    case 1 -> library.listAllBooks();
                    case 2 -> addBook(scanner, library);
                    case 3 -> updateBook(scanner, library);
                    case 4 -> removeBook(scanner, library);
                    case 5 -> library.listAllUsers();
                    case 6 -> addUser(scanner, library);
                    case 7 -> updateUser(scanner, library);
                    case 8 -> removeUser(scanner, library);
                    case 9 -> borrowBook(scanner, library);
                    case 10 -> returnBook(scanner, library);
                    case 11 -> library.listAllLoans();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida.");
                }

            } while (option != 0);

        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida, digite um número.");
        }
    }

    // ---------- Métodos auxiliares ----------

    private static void addBook(Scanner scanner, LibraryMySQL library) {
        System.out.print("Título: ");
        String title = scanner.nextLine().trim();
        System.out.print("Autor: ");
        String author = scanner.nextLine().trim();
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Número de cópias: ");
        int copies = Integer.parseInt(scanner.nextLine().trim());

        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || copies <= 0) {
            System.out.println("Dados inválidos, verifique e tente novamente.");
            return;
        }

        library.registerBook(title, author, isbn, copies);
        System.out.println("Livro adicionado com sucesso!");
    }

    private static void updateBook(Scanner scanner, LibraryMySQL library) {
        System.out.print("ISBN do livro a atualizar: ");
        String isbn = scanner.nextLine().trim();
        Book book = library.getBookService().findByIsbn(isbn);
        if (book == null) {
            System.out.println("Livro não encontrado.");
            return;
        }
        System.out.print("Novo título (" + book.getTitle() + "): ");
        String title = scanner.nextLine().trim();
        System.out.print("Novo autor (" + book.getAuthor() + "): ");
        String author = scanner.nextLine().trim();
        System.out.print("Novo ISBN (" + book.getIsbn() + "): ");
        String newIsbn = scanner.nextLine().trim();
        System.out.print("Novas cópias (" + book.getCopies() + "): ");
        int copies = Integer.parseInt(scanner.nextLine().trim());

        if (library.getBookService().updateBook(isbn,
                title.isEmpty() ? book.getTitle() : title,
                author.isEmpty() ? book.getAuthor() : author,
                newIsbn.isEmpty() ? book.getIsbn() : newIsbn,
                copies <= 0 ? book.getCopies() : copies)) {
            System.out.println("Livro atualizado com sucesso!");
        } else {
            System.out.println("Falha ao atualizar o livro.");
        }
    }

    private static void removeBook(Scanner scanner, LibraryMySQL library) {
        System.out.print("ISBN do livro a remover: ");
        String isbn = scanner.nextLine().trim();
        if (library.getBookService().removeBook(isbn)) {
            System.out.println("Livro removido com sucesso!");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    private static void addUser(Scanner scanner, LibraryMySQL library) {
        System.out.print("Nome do usuário: ");
        String name = scanner.nextLine().trim();
        System.out.print("Número de identificação: ");
        String id = scanner.nextLine().trim();
        System.out.print("Limite de livros: ");
        int limit = Integer.parseInt(scanner.nextLine().trim());

        if (name.isEmpty() || id.isEmpty() || limit <= 0) {
            System.out.println("Dados inválidos.");
            return;
        }

        library.registerUser(name, id, limit);
        System.out.println("Usuário adicionado com sucesso!");
    }

    private static void updateUser(Scanner scanner, LibraryMySQL library) {
        System.out.print("ID do usuário a atualizar: ");
        String id = scanner.nextLine().trim();
        User user = library.getUserService().findById(id);
        if (user == null) {
            System.out.println("Usuário não encontrado.");
            return;
        }
        System.out.print("Novo nome (" + user.getName() + "): ");
        String name = scanner.nextLine().trim();
        System.out.print("Novo ID (" + user.getIdNumber() + "): ");
        String newId = scanner.nextLine().trim();
        System.out.print("Novo limite de livros (" + user.getBorrowLimit() + "): ");
        int limit = Integer.parseInt(scanner.nextLine().trim());

        if (library.getUserService().updateUser(id,
                name.isEmpty() ? user.getName() : name,
                newId.isEmpty() ? user.getIdNumber() : newId,
                limit <= 0 ? user.getBorrowLimit() : limit)) {
            System.out.println("Usuário atualizado com sucesso!");
        } else {
            System.out.println("Falha ao atualizar usuário.");
        }
    }

    private static void removeUser(Scanner scanner, LibraryMySQL library) {
        System.out.print("ID do usuário a remover: ");
        String id = scanner.nextLine().trim();
        if (library.getUserService().removeUser(id)) {
            System.out.println("Usuário removido com sucesso!");
        } else {
            System.out.println("Usuário não encontrado.");
        }
    }

    private static void borrowBook(Scanner scanner, LibraryMySQL library) {
        System.out.print("ID do usuário: ");
        String userId = scanner.nextLine().trim();
        System.out.print("ISBN do livro: ");
        String isbn = scanner.nextLine().trim();

        Loan loan = library.borrowBook(userId, isbn);
        if (loan != null) {
            System.out.println("Empréstimo efetuado com sucesso!");
        } else {
            System.out.println("Falha ao efetuar empréstimo. Verifique limite de livros, disponibilidade ou dados inválidos.");
        }
    }

    private static void returnBook(Scanner scanner, LibraryMySQL library) {
        System.out.print("ID do usuário: ");
        String userId = scanner.nextLine().trim();

        List<Loan> activeLoans = library.getLoanService().getLoansByUser(userId);
        activeLoans.removeIf(l -> !l.isActive());

        if (activeLoans.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo encontrado para este usuário.");
            return;
        }

        System.out.println("Empréstimos ativos:");
        for (int i = 0; i < activeLoans.size(); i++) {
            Loan l = activeLoans.get(i);
            System.out.println((i + 1) + ". " + l.getBook().getTitle() + " (ISBN: " + l.getBook().getIsbn() + ")");
        }

        System.out.print("Escolha o número do empréstimo a devolver: ");
        int choice = Integer.parseInt(scanner.nextLine().trim());

        if (choice < 1 || choice > activeLoans.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Loan loan = activeLoans.get(choice - 1);
        if (library.returnBook(loan)) {
            System.out.println("Livro devolvido com sucesso!");
        } else {
            System.out.println("Falha na devolução do livro.");
        }
    }
}
