<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.time.LocalDate" %>
<%@ page import="com.senai.biblioteca.model.Usuario" %>
<%@ page import="com.senai.biblioteca.model.Livro" %>
<%@ page import="com.senai.biblioteca.model.Emprestimo" %>
<%!
    private String texto(String valor) {
        if (valor == null) return "";
        return valor.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
%>
<%
    List<Usuario> usuarios = (List<Usuario>) request.getAttribute("usuarios");
    List<Livro> livros = (List<Livro>) request.getAttribute("livros");
    List<Emprestimo> emprestimos = (List<Emprestimo>) request.getAttribute("emprestimos");
%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Empréstimos | Biblioteca Digital</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<header class="topbar compact">
    <div>
        <span class="eyebrow">Circulação</span>
        <h1>Empréstimos</h1>
    </div>
    <nav>
        <a href="index.jsp">Início</a>
        <a href="usuario">Usuários</a>
        <a href="livro">Livros</a>
    </nav>
</header>

<main class="shell two-columns">
    <section class="panel">
        <span class="eyebrow">Novo registro</span>
        <h2>Registrar empréstimo</h2>

        <% if (request.getAttribute("mensagem") != null) { %>
            <div class="alert success"><%= texto((String) request.getAttribute("mensagem")) %></div>
        <% } %>
        <% if (request.getAttribute("erro") != null) { %>
            <div class="alert error"><%= texto((String) request.getAttribute("erro")) %></div>
        <% } %>

        <form action="emprestimo" method="post" class="form-grid">
            <label>Usuário
                <select name="usuarioId" required>
                    <option value="">Selecione</option>
                    <% if (usuarios != null) {
                        for (Usuario usuario : usuarios) { %>
                        <option value="<%= usuario.getId() %>"><%= texto(usuario.getNome()) %> - <%= texto(usuario.getEmail()) %></option>
                    <% }} %>
                </select>
            </label>
            <label>Livro
                <select name="livroId" required>
                    <option value="">Selecione</option>
                    <% if (livros != null) {
                        for (Livro livro : livros) { %>
                        <option value="<%= livro.getId() %>"><%= texto(livro.getNome()) %> - <%= texto(livro.getLocalizacao()) %></option>
                    <% }} %>
                </select>
            </label>
            <button class="button primary" type="submit">Registrar empréstimo</button>
        </form>
    </section>

    <section class="panel wide">
        <div class="section-title">
            <div>
                <span class="eyebrow">Consulta</span>
                <h2>Histórico de empréstimos</h2>
            </div>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Livro</th>
                    <th>Usuário</th>
                    <th>Empréstimo</th>
                    <th>Prevista</th>
                    <th>Real</th>
                    <th>Multa</th>
                    <th>Ações</th>
                </tr>
                </thead>
                <tbody>
                <% if (emprestimos == null || emprestimos.isEmpty()) { %>
                    <tr><td colspan="8" class="empty">Nenhum empréstimo registrado.</td></tr>
                <% } else {
                    for (Emprestimo emprestimo : emprestimos) { %>
                    <tr>
                        <td><%= emprestimo.getId() %></td>
                        <td><%= texto(emprestimo.getLivro().getNome()) %></td>
                        <td><%= texto(emprestimo.getUsuario().getNome()) %></td>
                        <td><%= emprestimo.getDataEmprestimo() %></td>
                        <td><%= emprestimo.getDataDevolucaoPrevista() %></td>
                        <td><%= emprestimo.getDataDevolucaoReal() == null ? "-" : emprestimo.getDataDevolucaoReal() %></td>
                        <td><%= emprestimo.multa() > 0 ? "R$ 10,00" : "R$ 0,00" %></td>
                        <td class="table-actions stacked">
                            <% if (!emprestimo.devolvido()) { %>
                                <form action="emprestimo" method="post" class="inline-form">
                                    <input type="hidden" name="acao" value="devolver">
                                    <input type="hidden" name="id" value="<%= emprestimo.getId() %>">
                                    <input type="date" name="dataDevolucaoReal" value="<%= LocalDate.now() %>" required>
                                    <button type="submit">Devolver</button>
                                </form>
                            <% } %>
                            <a class="danger" href="emprestimo?acao=excluir&id=<%= emprestimo.getId() %>" onclick="return confirm('Excluir este empréstimo?')">Excluir</a>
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
