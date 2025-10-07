-- Script de inicialização de dados para o Microblog Jefferson - Unipar
-- Este script insere dados de exemplo para testar a aplicação

-- Inserir usuários de exemplo
INSERT INTO usuarios (nome, username) VALUES 
('Jefferson Silva', 'jefferson_unipar'),
('Maria Santos', 'maria_unipar'),
('João Oliveira', 'joao_unipar'),
('Ana Costa', 'ana_unipar'),
('Pedro Lima', 'pedro_unipar');

-- Inserir posts de exemplo
INSERT INTO posts (conteudo, autor_id, created_at, likes_count) VALUES 
('Bem-vindos ao microblog da Unipar! Primeiro post do Jefferson! #universidade #unipar', 1, NOW(), 0),
('Estudando Spring Boot na Unipar. Tecnologias incríveis! #java #spring #unipar', 1, NOW() - INTERVAL '1 hour', 0),
('Aula de programação web hoje foi excelente! #programacao #unipar', 2, NOW() - INTERVAL '2 hours', 0),
('Projeto de microblog ficando incrível! #projeto #unipar #jefferson', 1, NOW() - INTERVAL '3 hours', 0),
('Aprendendo sobre APIs REST na Unipar. Muito interessante! #api #rest #unipar', 3, NOW() - INTERVAL '4 hours', 0),
('Desenvolvimento web com Spring Boot é fantástico! #spring #web #unipar', 4, NOW() - INTERVAL '5 hours', 0),
('Banco de dados PostgreSQL funcionando perfeitamente! #postgresql #unipar', 5, NOW() - INTERVAL '6 hours', 0),
('Sistema de curtidas implementado com sucesso! #curtidas #unipar #jefferson', 1, NOW() - INTERVAL '7 hours', 0);

-- Inserir algumas curtidas de exemplo
INSERT INTO curtidas (post_id, usuario_id, created_at) VALUES 
(1, 2, NOW() - INTERVAL '30 minutes'),
(1, 3, NOW() - INTERVAL '25 minutes'),
(1, 4, NOW() - INTERVAL '20 minutes'),
(2, 2, NOW() - INTERVAL '15 minutes'),
(2, 5, NOW() - INTERVAL '10 minutes'),
(3, 1, NOW() - INTERVAL '5 minutes'),
(4, 2, NOW() - INTERVAL '2 minutes'),
(4, 3, NOW() - INTERVAL '1 minute');

-- Atualizar contadores de curtidas nos posts
UPDATE posts SET likes_count = 3 WHERE id = 1;
UPDATE posts SET likes_count = 2 WHERE id = 2;
UPDATE posts SET likes_count = 1 WHERE id = 3;
UPDATE posts SET likes_count = 2 WHERE id = 4;


