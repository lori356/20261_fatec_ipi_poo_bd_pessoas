SELECT * From tb_pessoa

--projeção
--INSERT INTO tb_pessoa
--(nome, fone, email)
--VALUES
--('Ana','77770000','ana@email.com')

--UPDATE tb_pessoa SET
--cod_pessoa = 4
--WHERE nome =Jonas;

-- INSERT INTO tb_pessoa
-- (nome, fone, email)
-- VALUES
-- ('Jonas','77774444','jonas@email.com')

-- ALTER TABLE tb_pessoa
-- ADD COLUMN ativo INTEGER DEFAULT 1
-- CHECK (ativo IN (0,1));

-- SELECT nome, email FROM tb_pessoa
-- WHERE cod_pessoa IN (2,3);

-- SELECT nome, email FROM tb_pessoa
-- WHERE cod_pessoa = 2 OR cod_pessoa =3;

-- UPDATE tb_pessoa SET
-- nome = 'José da Silva',
-- email= 'jose@email.com'
-- WHERE cod_pessoa =1;

--SELECT * FROM tb_pessoa;

-- INSERT INTO tb_pessoa
-- (nome, fone, email)
-- VALUES
-- ('João', '77447744', 'joao@email.com'),
-- ('Maria', '77887777', 'maria@email.com');

--SELECT * FROM tb_pessoa;

-- INSERT INTO tb_pessoa
-- (nome, fone, email)
-- VALUES
-- ('José', '12345678', 'jose@email.com');

-- CREATE TABLE tb_pessoa(
-- 	cod_pessoa SERIAL PRIMARY KEY,
-- 	nome VARCHAR(255),
-- 	fone VARCHAR(255),
-- 	email VARCHAR(255)
-- );