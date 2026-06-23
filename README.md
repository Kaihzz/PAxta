+--------------------------------------------------+
| Aula - MySQL: Primeiro acesso, comandos básicos. |
+--------------------------------------------------+
|           Comandos utilizados na aula            |
+--------------------------------------------------+

## Verificando o status atual do servidor MySQL:
sc query MySQL57

## Parando o servidor MySQL:
net stop MySQL57

## Iniciando o servidor MySQL:
net start MySQL57

## Testando a conexão com o root:
mysql -u root -p

## Alterar a senha do usuário root:
ALTER USER 'root'@'localhost' IDENTIFIED BY 'root';

## Mostrar informações sobre a versão e porta padrão do bd:
show variables like 'version%';
show variables like 'port%';

## Mostrar todos usuários:
SELECT User, Host FROM mysql.user;

## criar um usuário:
CREATE USER 'aluno'@'localhost' IDENTIFIED BY '123';

## conceder permissão:
GRANT ALL PRIVILEGES ON  *.* TO 'aluno'@'localhost';

## recarregar os privilégios ajustados.
FLUSH PRIVILEGES;

## Testando a conexão com o usuário 'aluno'@'localhost':
mysql -u aluno -p -h localhost

## Verificando qual usuário está conectado ao banco na atual sessão:
SELECT USER();

## remover usuário:
DROP USER 'aluno'@'localhost';

## Mostrar todos os bancos de dados
SHOW DATABASES;

## Criar um banco de dados:
CREATE DATABASE biblioteca;

## informando ao MySQL qual banco/schema será utilizado:
USE biblioteca;

## Mostra qual banco/schema está sendo utilizado:
SELECT DATABASE();

## Mostrando as tabelas do banco selecionado para utilização:
SHOW TABLES;

## Descrição da tabela:
DESC livro;

## Criar uma tabela:
CREATE TABLE livro (
livro_id INTEGER,
livro_nome VARCHAR(20));

## mostrar a storage engine da tabela:
SHOW CREATE TABLE livro\G

-------------------------
Storage Engines: MyISAM, InnoDB
• O InnoDB possui travamento no nível de linha, o MyISAM só pode travar no
nível de tabela completo.
• O InnoDB possui uma melhor recuperação de falhas.
• O MyISAM possui FULLTEXTíndices de pesquisa, o InnoDB não tinha até o
MySQL 5.6 (fevereiro de 2013).
• O InnoDB implementa transações, chaves estrangeiras e restrições de
relacionamento, o MyISAM não.

-------------------------

## Alterar a storage engine da tabela:
ALTER TABLE livro ENGINE = MyISAM;


----------------------------
COLLATIONS  ?
CHARSETS   ?
Um Charset (character set) é um conjunto de símbolos e codificações.
Exemplos de Charset: latin1, utf8, ascii, binary, geostd8,...

Um Collation é um conjunto de regras para comparar caracteres em um conjunto de caracteres (charset).
Exemplos de Collation: latin1_swedish_ci, utf8_general_ci, ascii_general_ci, binary, geostd8_general_ci

----------------------------

## Charset  suportados pelo MySQL
SHOW CHARACTER SET;

## Charset e o Collation de um banco de dados específico
USE nome_banco_de_dados;
show variables like "character_set_database";
show variables like "collation_database";

## Mostra o Collation de todas as colunas de uma tabela.
SHOW FULL COLUMNS FROM nome_tabela;

## Alterar o charset de uma tabela e seus campos:
ALTER TABLE tabela CONVERT TO CHARACTER SET utf8 COLLATE utf8_general_ci;

## Alterar o charset de um banco de dados:
ALTER DATABASE  nbanco CHARACTER SET utf8 COLLATE utf8_general_ci;

## remover tabela:
DROP TABLE livro;

## Remover um banco de dados:
DROP DATABASE biblioteca;
