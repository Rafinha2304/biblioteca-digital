package com.senai.biblioteca.dao;

import com.senai.biblioteca.model.Usuario;

import javax.persistence.EntityManager;
import java.util.List;

public class UsuarioDAO {
    private final EntityManager em;

    public UsuarioDAO(EntityManager em) {
        this.em = em;
    }

    public void salvar(Usuario usuario) {
        try {
            em.getTransaction().begin();
            if (usuario.getId() == null) {
                em.persist(usuario);
            } else {
                em.merge(usuario);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        }
    }

    public Usuario buscar(Long id) {
        return em.find(Usuario.class, id);
    }

    public List<Usuario> listar() {
        return em.createQuery("from Usuario u order by u.nome", Usuario.class).getResultList();
    }

    public void excluir(Long id) {
        try {
            em.getTransaction().begin();
            Usuario usuario = em.find(Usuario.class, id);
            if (usuario != null) {
                em.remove(usuario);
            } else {
                throw new IllegalArgumentException("Usuario nao encontrado.");
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        }
    }
}
