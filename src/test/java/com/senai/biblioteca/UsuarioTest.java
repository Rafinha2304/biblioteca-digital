
package com.senai.biblioteca;

import static org.junit.Assert.*;
import org.junit.Test;
import com.senai.biblioteca.model.Usuario;
import com.senai.biblioteca.util.SenhaUtil;

public class UsuarioTest {
    @Test
    public void deveAceitarEmailValido(){
        Usuario u = new Usuario();
        u.setEmail("teste@email.com");
        assertTrue(u.emailValido());
    }

    @Test
    public void deveRecusarEmailSemArroba(){
        Usuario u = new Usuario();
        u.setEmail("teste.email.com");
        assertFalse(u.emailValido());
    }

    @Test
    public void deveGerarHashDaSenha(){
        String hash = SenhaUtil.gerarHash("123456");
        assertNotEquals("123456", hash);
        assertEquals(64, hash.length());
    }
}
