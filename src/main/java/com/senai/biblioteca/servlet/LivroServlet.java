package com.senai.biblioteca.servlet;

import com.senai.biblioteca.dao.LivroDAO;
import com.senai.biblioteca.model.Livro;
import com.senai.biblioteca.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class LivroServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            LivroDAO dao = new LivroDAO(em);
            String acao = req.getParameter("acao");

            if ("excluir".equals(acao)) {
                dao.excluir(Long.parseLong(req.getParameter("id")));
                req.setAttribute("mensagem", "Livro excluido com sucesso.");
            } else if ("editar".equals(acao)) {
                req.setAttribute("livroEdicao", dao.buscar(Long.parseLong(req.getParameter("id"))));
            }

            req.setAttribute("livros", dao.listar());
        } catch (Exception e) {
            req.setAttribute("erro", "Nao foi possivel processar livros: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("livro.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            Livro livro = new Livro();
            String id = req.getParameter("id");

            if (id != null && !id.isBlank()) {
                livro.setId(Long.parseLong(id));
            }

            livro.setNome(req.getParameter("nome"));
            livro.setGenero(req.getParameter("genero"));
            livro.setLocalizacao(req.getParameter("localizacao"));

            new LivroDAO(em).salvar(livro);
            req.setAttribute("mensagem", "Livro salvo com sucesso.");
        } catch (Exception e) {
            req.setAttribute("erro", "Nao foi possivel salvar livro: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }

        doGet(req, resp);
    }
}
