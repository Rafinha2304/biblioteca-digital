package com.senai.biblioteca;

import org.junit.Test;

import com.senai.biblioteca.model.Emprestimo;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class EmprestimoTest {
    @Test
    public void deveCalcularDataPrevistaComDezDias() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setDataEmprestimo(LocalDate.of(2026, 6, 1));

        emprestimo.calcular();

        assertEquals(LocalDate.of(2026, 6, 11), emprestimo.getDataDevolucaoPrevista());
    }

    @Test
    public void deveCobrarMultaQuandoAtrasar() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setDataEmprestimo(LocalDate.of(2026, 6, 1));
        emprestimo.calcular();
        emprestimo.setDataDevolucaoReal(LocalDate.of(2026, 6, 12));

        assertEquals(10.0, emprestimo.multa(), 0.001);
    }

    @Test
    public void naoDeveCobrarMultaQuandoDevolverNoPrazo() {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setDataEmprestimo(LocalDate.of(2026, 6, 1));
        emprestimo.calcular();
        emprestimo.setDataDevolucaoReal(LocalDate.of(2026, 6, 11));

        assertEquals(0.0, emprestimo.multa(), 0.001);
    }
}
