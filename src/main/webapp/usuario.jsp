<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.senai.biblioteca.model.Usuario" %>
<%!
    private String texto(String valor) {
        if (valor == null) return "";
        return valor.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    Usuario usuarioEdicao = (Usuario) request.getAttribute("usuarioEdicao");
    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Usuários | Biblioteca Digital</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header class="topbar compact">
    <div>
        <span class="eyebrow">Cadastro</span>
        <h1>Usuários</h1>
    </div>
    <nav>
        <a href="index.jsp">Início</a>
        <a href="livro">Livros</a>
        <a href="emprestimo">Empréstimos</a>
    </nav>
</header>

<main class="shell two-columns">
    <section class="panel">
        <span class="eyebrow"><%= usuarioEdicao == null ? "Novo registro" : "Atualização" %></span>
        <h2><%= usuarioEdicao == null ? "Cadastrar usuário" : "Editar usuário" %></h2>

        <% if (request.getAttribute("mensagem") != null) { %>
            <div class="alert success"><%= texto((String) request.getAttribute("mensagem")) %></div>
        <% } %>
        <% if (request.getAttribute("erro") != null) { %>
            <div class="alert error"><%= texto((String) request.getAttribute("erro")) %></div>
        <% } %>

        <form action="usuario" method="post" class="form-grid">
            <input type="hidden" name="id" value="<%= usuarioEdicao != null ? usuarioEdicao.getId() : "" %>">
            <label>Nome
                <input name="nome" value="<%= usuarioEdicao != null ? texto(usuarioEdicao.getNome()) : "" %>" required maxlength="120">
            </label>
            <label>E-mail
                <input name="email" type="email" value="<%= usuarioEdicao != null ? texto(usuarioEdicao.getEmail()) : "" %>" required maxlength="160">
            </label>
            <label>Senha <small><%= usuarioEdicao == null ? "" : "deixe em branco para manter" %></small>
                <input name="senha" type="password" <%= usuarioEdicao == null ? "required" : "" %> maxlength="40">
            </label>
            <button class="button primary" type="submit">Salvar usuário</button>
        </form>
    </section>

    <section class="panel wide">
        <div class="section-title">
            <div>
                <span class="eyebrow">Consulta</span>
                <h2>Usuários cadastrados</h2>
            </div>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Nome</th>
                    <th>E-mail</th>
                    <th>Ações</th>
                </tr>
                </thead>
                <tbody>
                <% if (usuarios == null || usuarios.isEmpty()) { %>
                    <tr><td colspan="4" class="empty">Nenhum usuário cadastrado.</td></tr>
                <% } else {
                    for (Usuario usuario : usuarios) { %>
                    <tr>
                        <td><%= usuario.getId() %></td>
                        <td><%= texto(usuario.getNome()) %></td>
                        <td><%= texto(usuario.getEmail()) %></td>
                        <td class="table-actions">
                            <a href="usuario?acao=editar&id=<%= usuario.getId() %>">Editar</a>
                            <a class="danger" href="usuario?acao=excluir&id=<%= usuario.getId() %>" onclick="return confirm('Excluir este usuário?')">Excluir</a>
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
