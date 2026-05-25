-- ATENÇÃO: Rode este script apenas APÓS o Spring Boot ter iniciado ao menos uma vez
-- para que o Hibernate crie as tabelas automaticamente.

-- 1. Inserindo Clientes
INSERT INTO tb_cliente (nome, cpf) VALUES
('João Silva', '111.111.111-11'),
('Maria Oliveira', '222.222.222-22'),
('Carlos Santos', '333.333.333-33'),
('Ana Costa', '444.444.444-44'),
('Pedro Souza', '555.555.555-55');

-- 2. Inserindo Guichês
INSERT INTO tb_guiche (numero, tipo_atendimento) VALUES
(1, 'Geral'),
(2, 'Geral'),
(3, 'Prioritário');

-- 3. Inserindo Atendentes
INSERT INTO tb_atendente (nome, matricula) VALUES
('Atendente A', 'MAT001'),
('Atendente B', 'MAT002'),
('Atendente C', 'MAT003');

-- 4. Inserindo Atendimentos Simulados
-- Cenário A: Terça-feira (12/05/2026) - Fluxo Normal, TME (Espera) baixo (~5 min)
INSERT INTO tb_atendimento (senha, prioridade, status, data_hora_chegada, data_hora_inicio_atendimento, data_hora_fim_atendimento, cliente_id, guiche_id, atendente_id, processado_etl) VALUES
('N001', 'NORMAL', 'FINALIZADO', '2026-05-12 14:00:00', '2026-05-12 14:05:00', '2026-05-12 14:15:00', 1, 1, 1, false),
('N002', 'NORMAL', 'FINALIZADO', '2026-05-12 14:10:00', '2026-05-12 14:16:00', '2026-05-12 14:26:00', 2, 2, 2, false);

-- Cenário B: Segunda-feira (11/05/2026) pela manhã - O Gargalo!
-- Pico de prioridades IDOSO com altos tempos de espera (TME subindo para 35, 45, 55 minutos)
-- Esse é o cenário que o nosso script de Data Mining diz que vai prever!
INSERT INTO tb_atendimento (senha, prioridade, status, data_hora_chegada, data_hora_inicio_atendimento, data_hora_fim_atendimento, cliente_id, guiche_id, atendente_id, processado_etl) VALUES
('I001', 'IDOSO', 'FINALIZADO', '2026-05-11 08:00:00', '2026-05-11 08:35:00', '2026-05-11 08:50:00', 3, 3, 3, false),
('I002', 'IDOSO', 'FINALIZADO', '2026-05-11 08:05:00', '2026-05-11 08:50:00', '2026-05-11 09:10:00', 4, 3, 3, false),
('I003', 'IDOSO', 'FINALIZADO', '2026-05-11 08:15:00', '2026-05-11 09:10:00', '2026-05-11 09:30:00', 5, 3, 3, false);
