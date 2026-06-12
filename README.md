# Biblioteca Digital

Aplicação Java Web JSP/Servlet/JPA para gerenciamento de uma biblioteca digital, com cadastro de usuários, livros e empréstimos.

## Funcionalidades

- Cadastro, consulta, edição e exclusão de usuários.
- Validação de e-mail com `@` e domínio.
- Senha armazenada como hash SHA-256.
- Cadastro, consulta, edição e exclusão de livros.
- Registro de empréstimos com usuário, livro e data do empréstimo.
- Cálculo automático da devolução prevista em 10 dias.
- Registro de devolução real.
- Multa fixa de R$ 10,00 quando a devolução real ultrapassa a data prevista.
- Persistência em MySQL usando JPA/Hibernate.
- Testes com JUnit.

## Tecnologias

- Java 11
- JSP e Servlets
- JPA 2.2 com Hibernate
- MySQL
- Maven
- JUnit 4
- Apache Tomcat 9

## Como importar no Eclipse

1. Abra o Eclipse.
2. Vá em `File > Import`.
3. Escolha `Maven > Existing Maven Projects`.
4. Selecione a pasta do projeto.
5. Confirme se o arquivo `pom.xml` apareceu marcado.
6. Clique em `Finish`.
7. Aguarde o Maven baixar as dependências.
8. Clique com o botão direito no projeto e vá em `Properties`.
9. Em `Project Facets`, marque `Dynamic Web Module` e `Java`.
10. Use Java 11 e Tomcat 9 para manter compatibilidade com `javax.servlet`.

## Como criar o banco no MySQL Workbench

1. Abra o MySQL Workbench.
2. Conecte no servidor local.
3. Abra uma nova aba SQL.
4. Execute o arquivo `database.sql` deste projeto.
5. O banco `biblioteca_digital` será criado com as tabelas `Usuario`, `Livro` e `Emprestimo`.

Também é possível executar manualmente:

```sql
CREATE DATABASE IF NOT EXISTS biblioteca_digital
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

## Como configurar a conexão MySQL

Edite o arquivo:

`src/main/resources/META-INF/persistence.xml`

Confira estes campos:

```xml
<property name="javax.persistence.jdbc.url"
          value="jdbc:mysql://localhost:3306/biblioteca_digital?useSSL=false&amp;allowPublicKeyRetrieval=true&amp;serverTimezone=America/Sao_Paulo"/>
<property name="javax.persistence.jdbc.user" value="root"/>
<property name="javax.persistence.jdbc.password" value=""/>
```

Se seu MySQL tiver senha, coloque a senha no campo `javax.persistence.jdbc.password`.

Exemplo usado em ambiente local com usuário `root` e senha `root123`:

```xml
<property name="javax.persistence.jdbc.user" value="root"/>
<property name="javax.persistence.jdbc.password" value="root123"/>
```

Depois de alterar esse arquivo, reinicie o Tomcat para a nova configuração ser carregada.

## Como rodar no Tomcat pelo Eclipse

1. No Eclipse, abra a aba `Servers`.
2. Clique em `No servers are available. Click this link to create a new server`.
3. Escolha `Apache > Tomcat v9.0 Server`.
4. Aponte para a pasta onde o Tomcat 9 está instalado.
5. Clique com o botão direito no servidor e escolha `Add and Remove`.
6. Adicione o projeto `biblioteca-digital`.
7. Clique em `Finish`.
8. Inicie o servidor.
9. Acesse no navegador:

```text
http://localhost:8080/biblioteca-digital/
```