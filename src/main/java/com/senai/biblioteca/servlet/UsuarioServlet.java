package com.senai.biblioteca.servlet;

import com.senai.biblioteca.dao.UsuarioDAO;
import com.senai.biblioteca.model.Usuario;
import com.senai.biblioteca.util.JPAUtil;
import com.senai.biblioteca.util.SenhaUtil;

import javax.persistence.EntityManager;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class UsuarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            UsuarioDAO dao = new UsuarioDAO(em);
            String acao = req.getParameter("acao");

            if ("excluir".equals(acao)) {
                dao.excluir(Long.parseLong(req.getParameter("id")));
                req.setAttribute("mensagem", "Usuario excluido com sucesso.");
            } else if ("editar".equals(acao)) {
                req.setAttribute("usuarioEdicao", dao.buscar(Long.parseLong(req.getParameter("id"))));
            }

            req.setAttribute("usuarios", dao.listar());
        } catch (Exception e) {
            req.setAttribute("erro", "Nao foi possivel processar usuarios: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }

        RequestDispatcher dispatcher = req.getRequestDispatcher("usuario.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        EntityManager em = null;

        try {
            em = JPAUtil.getEntityManager();
            Usuario usuario = new Usuario();
            String id = req.getParameter("id");
            String senha = req.getParameter("senha");

            if (id != null && !id.isBlank()) {
                usuario.setId(Long.parseLong(id));
            }

            usuario.setNome(req.getParameter("nome"));
            usuario.setEmail(req.getParameter("email"));

            if (usuario.getId() == null || senha != null && !senha.isBlank()) {
                usuario.setSenha(SenhaUtil.gerarHash(senha));
            } else {
                Usuario usuarioAtual = new UsuarioDAO(em).buscar(usuario.getId());
                if (usuarioAtual == null) {
                    throw new IllegalArgumentException("Usuario nao encontrado para atualizacao.");
                }
                usuario.setSenha(usuarioAtual.getSenha());
            }

            if (!usuario.emailValido()) {
                req.setAttribute("erro", "Informe um e-mail valido contendo @ e dominio.");
            } else {
                new UsuarioDAO(em).salvar(usuario);
                req.setAttribute("mensagem", "Usuario salvo com sucesso.");
            }
        } catch (Exception e) {
            req.setAttribute("erro", "Nao foi possivel salvar usuario: " + e.getMessage());
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }

        doGet(req, resp);
    }
}
