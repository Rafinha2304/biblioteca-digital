<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.senai.biblioteca.model.Livro" %>
<%!
    private String texto(String valor) {
        if (valor == null) return "";
        return valor.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    Livro livroEdicao = (Livro) request.getAttribute("livroEdicao");
    List<Livro> livros = (List<Livro>) request.getAttribute("livros");
%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Livros | Biblioteca Digital</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header class="topbar compact">
    <div>
        <span class="eyebrow">Acervo</span>
        <h1>Livros</h1>
    </div>
    <nav>
        <a href="index.jsp">Início</a>
        <a href="usuario">Usuários</a>
        <a href="emprestimo">Empréstimos</a>
    </nav>
</header>

<main class="shell two-columns">
    <section class="panel">
        <span class="eyebrow"><%= livroEdicao == null ? "Novo registro" : "Atualização" %></span>
        <h2><%= livroEdicao == null ? "Cadastrar livro" : "Editar livro" %></h2>

        <% if (request.getAttribute("mensagem") != null) { %>
            <div class="alert success"><%= texto((String) request.getAttribute("mensagem")) %></div>
        <% } %>
        <% if (request.getAttribute("erro") != null) { %>
            <div class="alert error"><%= texto((String) request.getAttribute("erro")) %></div>
        <% } %>

        <form action="livro" method="post" class="form-grid">
            <input type="hidden" name="id" value="<%= livroEdicao != null ? livroEdicao.getId() : "" %>">
            <label>Nome do livro
                <input name="nome" value="<%= livroEdicao != null ? texto(livroEdicao.getNome()) : "" %>" required maxlength="160">
            </label>
            <label>Gênero
                <input name="genero" value="<%= livroEdicao != null ? texto(livroEdicao.getGenero()) : "" %>" required maxlength="100">
            </label>
            <label>Localização
                <input name="localizacao" value="<%= livroEdicao != null ? texto(livroEdicao.getLocalizacao()) : "" %>" required maxlength="100">
            </label>
            <button class="button primary" type="submit">Salvar livro</button>
        </form>
    </section>

    <section class="panel wide">
        <div class="section-title">
            <div>
                <span class="eyebrow">Consulta</span>
                <h2>Livros cadastrados</h2>
            </div>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Nome</th>
                    <th>Gênero</th>
                    <th>Localização</th>
                    <th>Ações</th>
                </tr>
                </thead>
                <tbody>
                <% if (livros == null || livros.isEmpty()) { %>
                    <tr><td colspan="5" class="empty">Nenhum livro cadastrado.</td></tr>
                <% } else {
                    for (Livro livro : livros) { %>
                    <tr>
                        <td><%= livro.getId() %></td>
                        <td><%= texto(livro.getNome()) %></td>
                        <td><%= texto(livro.getGenero()) %></td>
                        <td><%= texto(livro.getLocalizacao()) %></td>
                        <td class="table-actions">
                            <a href="livro?acao=editar&id=<%= livro.getId() %>">Editar</a>
                            <a class="danger" href="livro?acao=excluir&id=<%= livro.getId() %>" onclick="return confirm('Excluir este livro?')">Excluir</a>
                        </td>
                    </tr>
                <% }} %>
                </tbody>
            </table>
        </div>
    </section>
</main>
</body>
</html>
