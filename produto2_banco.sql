-- ============================================================
-- Produto 2 - Banco de Dados PostgreSQL no Azure
-- Tema: Tabela de Filmes
-- ============================================================

-- Criação da tabela
CREATE TABLE filmes (
    id          SERIAL PRIMARY KEY,
    titulo      VARCHAR(150)   NOT NULL,
    genero      VARCHAR(50)    NOT NULL,
    ano         INTEGER        NOT NULL,
    diretor     VARCHAR(100)   NOT NULL,
    nota        NUMERIC(3, 1)  CHECK (nota >= 0 AND nota <= 10),
    duracao_min INTEGER
);

-- Inserção de dados
INSERT INTO filmes (titulo, genero, ano, diretor, nota, duracao_min) VALUES
    ('O Poderoso Chefão',        'Drama/Crime',  1972, 'Francis Ford Coppola', 9.2, 175),
    ('Interestelar',             'Ficção Científica', 2014, 'Christopher Nolan', 8.6, 169),
    ('Clube da Luta',            'Drama/Thriller', 1999, 'David Fincher',      8.8, 139),
    ('Parasita',                 'Drama/Suspense', 2019, 'Bong Joon-ho',       8.5, 132),
    ('De Volta para o Futuro',   'Aventura/Ficção', 1985, 'Robert Zemeckis',   8.5, 116),
    ('O Senhor dos Anéis: A Sociedade do Anel', 'Fantasia', 2001, 'Peter Jackson', 8.8, 228),
    ('Matrix',                   'Ficção Científica', 1999, 'Lana e Lilly Wachowski', 8.7, 136),
    ('Coringa',                  'Drama/Thriller', 2019, 'Todd Phillips',      8.4, 122),
    ('Forrest Gump',             'Drama/Romance', 1994, 'Robert Zemeckis',     8.8, 142),
    ('Vingadores: Ultimato',     'Ação/Aventura', 2019, 'Anthony e Joe Russo', 8.4, 181);

-- ============================================================
-- Query de seleção (SELECT)
-- ============================================================

-- Todos os filmes ordenados por nota (decrescente)
SELECT
    id,
    titulo,
    genero,
    ano,
    diretor,
    nota,
    duracao_min
FROM filmes
ORDER BY nota DESC;

-- Filmes com nota acima de 8.5
SELECT titulo, nota, ano
FROM filmes
WHERE nota > 8.5
ORDER BY nota DESC;

-- Média de nota e total de filmes por gênero
SELECT
    genero,
    COUNT(*)            AS total_filmes,
    ROUND(AVG(nota), 2) AS media_nota
FROM filmes
GROUP BY genero
ORDER BY media_nota DESC;
