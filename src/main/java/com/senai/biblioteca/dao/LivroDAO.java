package com.senai.biblioteca.dao;

import com.senai.biblioteca.model.Livro;

import javax.persistence.EntityManager;
import java.util.List;

public class LivroDAO {
    private final EntityManager em;

    public LivroDAO(EntityManager em) {
        this.em = em;
    }

    public void salvar(Livro livro) {
        try {
            em.getTransaction().begin();
            if (livro.getId() == null) {
                em.persist(livro);
            } else {
                em.merge(livro);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        }
    }

    public Livro buscar(Long id) {
        return em.find(Livro.class, id);
    }

    public List<Livro> listar() {
        return em.createQuery("from Livro l order by l.nome", Livro.class).getResultList();
    }

    public void excluir(Long id) {
        try {
            em.getTransaction().begin();
            Livro livro = em.find(Livro.class, id);
            if (livro != null) {
                em.remove(livro);
            } else {
                throw new IllegalArgumentException("Livro nao encontrado.");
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
