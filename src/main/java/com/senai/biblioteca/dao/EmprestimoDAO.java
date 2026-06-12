package com.senai.biblioteca.dao;

import com.senai.biblioteca.model.Emprestimo;

import javax.persistence.EntityManager;
import java.util.List;

public class EmprestimoDAO {
    private final EntityManager em;

    public EmprestimoDAO(EntityManager em) {
        this.em = em;
    }

    public void salvar(Emprestimo emprestimo) {
        try {
            em.getTransaction().begin();
            if (emprestimo.getId() == null) {
                em.persist(emprestimo);
            } else {
                em.merge(emprestimo);
            }
            em.getTransaction().commit();
        } catch (RuntimeException e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        }
    }

    public Emprestimo buscar(Long id) {
        return em.find(Emprestimo.class, id);
    }

    public List<Emprestimo> listar() {
        return em.createQuery("from Emprestimo e order by e.dataEmprestimo desc", Emprestimo.class).getResultList();
    }

    public void excluir(Long id) {
        try {
            em.getTransaction().begin();
            Emprestimo emprestimo = em.find(Emprestimo.class, id);
            if (emprestimo != null) {
                em.remove(emprestimo);
            } else {
                throw new IllegalArgumentException("Emprestimo nao encontrado.");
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
