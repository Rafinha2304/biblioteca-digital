<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Biblioteca Digital</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header class="topbar">
    <div>
        <span class="eyebrow">Sistema Web JSP</span>
        <h1>Biblioteca Digital</h1>
    </div>
    <nav>
        <a href="usuario">Usuários</a>
        <a href="livro">Livros</a>
        <a href="emprestimo">Empréstimos</a>
    </nav>
</header>

<main class="shell">
    <section class="hero">
        <div>
            <span class="eyebrow">Gestão de empréstimos</span>
            <h2>Controle usuários, livros e devoluções em uma aplicação Java Web organizada.</h2>
            <p>Projeto com Servlets, JSP, JPA, MySQL, regras de devolução em 10 dias e multa automática de R$ 10,00 em caso de atraso.</p>
            <div class="actions">
                <a class="button primary" href="emprestimo">Registrar empréstimo</a>
                <a class="button secondary" href="livro">Cadastrar livro</a>
            </div>
        </div>
    </section>

    <section class="dashboard-grid">
        <a class="module-card" href="usuario">
            <strong>Usuários</strong>
            <span>Cadastro, consulta, edição e exclusão de usuários com validação de e-mail.</span>
        </a>
        <a class="module-card" href="livro">
            <strong>Livros</strong>
            <span>Organize nome, gênero e localização física do acervo.</span>
        </a>
        <a class="module-card" href="emprestimo">
            <strong>Empréstimos</strong>
            <span>Calcule devolução prevista, registre devolução real e acompanhe multas.</span>
        </a>
    </section>
</main>
</body>
</html>
