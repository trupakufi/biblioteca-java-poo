-- ---------- Tabela Books ----------
CREATE TABLE IF NOT EXISTS books (
    isbn VARCHAR(20) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    copies INT NOT NULL
);

-- Dados iniciais
INSERT INTO books (isbn, title, author, copies) VALUES
('ISBN001', 'Clean Code', 'Robert C. Martin', 5),
('ISBN002', 'Effective Java', 'Joshua Bloch', 3),
('ISBN003', 'Java Concurrency in Practice', 'Brian Goetz', 2);

-- ---------- Tabela Users ----------
CREATE TABLE IF NOT EXISTS users (
    id_number VARCHAR(20) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    borrow_limit INT NOT NULL
);

-- Dados iniciais
INSERT INTO users (id_number, name, borrow_limit) VALUES
('U001', 'João Silva', 3),
('U002', 'Maria Santos', 2),
('U003', 'Pedro Oliveira', 4);

-- ---------- Tabela Loans ----------
CREATE TABLE IF NOT EXISTS loans (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id VARCHAR(20) NOT NULL,
    isbn VARCHAR(20) NOT NULL,
    loan_date DATE NOT NULL,
    return_date DATE,
    active BOOLEAN NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id_number),
    FOREIGN KEY (isbn) REFERENCES books(isbn)
);

-- Dados iniciais
INSERT INTO loans (user_id, isbn, loan_date, return_date, active) VALUES
('U001', 'ISBN001', '2025-11-01', NULL, TRUE),
('U002', 'ISBN002', '2025-11-10', '2025-11-20', FALSE);
