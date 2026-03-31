package com.projeto.connection;

import br.com.projeto.connection.Conexao;
import org.junit.Test;
import static org.junit.Assert.*;
import java.sql.Connection;
import java.sql.SQLException;


public class ConexaoTest {
    // Cenário 1 : Conexão com SUCESSO
    @Test
    public void testConexaoSucesso(){
        try {
            Connection conn = Conexao.getConexao();
            assertNotNull("A conexão não deve ser nula!", conn);
            System.out.println("Conexao com sucesso ");
            conn.close();
        }
        catch (Exception e){
            fail("Não deveria lançar exceção: "+e.getMessage());
        }

    }

    // Cenário 2 : Conexão com FALHA

    @Test
    public void testConexaoFalha(){
        try {
            Connection conn = java.sql.DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/biblioteca",
                    "root",
                    "123444"
            );
            fail("Deveria ter lançado uma SQLException");
        }catch (SQLException e){
            assertNotNull("A exceção deve ter mensagem ", e.getMessage());
            System.out.println("Falha esperada:  "+e.getMessage());
        }
    }



}
