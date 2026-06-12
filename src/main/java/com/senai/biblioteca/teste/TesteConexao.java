package com.senai.biblioteca.teste;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TesteConexao {

    public static void main(String[] args) {
        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotecaPU");
            EntityManager em = emf.createEntityManager();

            System.out.println("Conexao com banco realizada com sucesso!");

            em.close();
            emf.close();
        } catch (Exception e) {
            System.out.println("Erro ao conectar:");
            e.printStackTrace();
        }
    }
}
