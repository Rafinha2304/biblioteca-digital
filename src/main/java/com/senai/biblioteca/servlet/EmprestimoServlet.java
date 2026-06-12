package com.senai.biblioteca.servlet;

import com.senai.biblioteca.dao.EmprestimoDAO;
import com.senai.biblioteca.dao.LivroDAO;
import com.senai.biblioteca.dao.UsuarioDAO;
import com.senai.biblioteca.model.Emprestimo;
import com.senai.biblioteca.model.Livro;
import com.senai.biblioteca.model.Usuario;
import com.senai.biblioteca.util.JPAUtil;

import javax.persistence.EntityManager;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

public class EmprestimoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            EmprestimoDAO emprestimoDAO = new EmprestimoDAO(em);
            UsuarioDAO usuarioDAO = new UsuarioDAO(em);
            LivroDAO livroDAO = new LivroDAO(em);
            String acao = req.getParameter("acao");

            if ("excluir".equals(acao)) {
                emprestimoDAO.excluir(Long.parseLong(req.getParameter("id")));
                req.setAttribute("mensagem", "Emprestimo excluido com sucesso.");
            }

            req.setAttribute("emprestimos", emprestimoDAO.listar());
            req.setAttribute("usuarios", usuarioDAO.listar());
            req.setAttribute("livros", livroDAO.listar());
        } catch (Exception e) {
            req.setAttribute("erro", "Nao foi possivel processar emprestimos: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("emprestimo.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            String acao = req.getParameter("acao");
            EmprestimoDAO emprestimoDAO = new EmprestimoDAO(em);

            if ("devolver".equals(acao)) {
                registrarDevolucao(req, emprestimoDAO);
            } else {
                registrarEmprestimo(req, em, emprestimoDAO);
            }
        } catch (Exception e) {
            req.setAttribute("erro", "Nao foi possivel salvar emprestimo: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }

        doGet(req, resp);
    }

    private void registrarEmprestimo(HttpServletRequest req, EntityManager em, EmprestimoDAO emprestimoDAO) {
        Usuario usuario = new UsuarioDAO(em).buscar(Long.parseLong(req.getParameter("usuarioId")));
        Livro livro = new LivroDAO(em).buscar(Long.parseLong(req.getParameter("livroId")));

        if (usuario == null || livro == null) {
            throw new IllegalArgumentException("Usuario ou livro nao encontrado.");
        }

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setUsuario(usuario);
        emprestimo.setLivro(livro);
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.calcular();

        emprestimoDAO.salvar(emprestimo);
        req.setAttribute("mensagem", "Emprestimo registrado. Devolucao prevista para " + emprestimo.getDataDevolucaoPrevista() + ".");
    }

    private void registrarDevolucao(HttpServletRequest req, EmprestimoDAO emprestimoDAO) {
        Emprestimo emprestimo = emprestimoDAO.buscar(Long.parseLong(req.getParameter("id")));

        if (emprestimo == null) {
            throw new IllegalArgumentException("Emprestimo nao encontrado.");
        }

        emprestimo.setDataDevolucaoReal(LocalDate.parse(req.getParameter("dataDevolucaoReal")));
        emprestimoDAO.salvar(emprestimo);

        if (emprestimo.multa() > 0) {
            req.setAttribute("mensagem", "Devolucao registrada com atraso. Multa: R$ 10,00.");
        } else {
            req.setAttribute("mensagem", "Devolucao registrada sem multa.");
        }
    }
}
