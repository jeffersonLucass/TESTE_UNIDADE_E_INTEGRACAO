package br.com.projeto.dao;

import br.com.projeto.connection.Conexao;
import br.com.projeto.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UsuarioDAO {

    public void salvar(Usuario usuario){

        String sql = "INSERT INTO tab_usuario (nome,email) VALUES (?,?)";

        try (Connection conn = Conexao.getConexao();
             PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,usuario.getNome());
            stmt.setString(2,usuario.getEmail());
            stmt.executeUpdate();

            System.out.println("Usuário Salvo com sucesso!");

        } catch (SQLException e){
            System.out.println("Erro ao salvar o usúario: " + e.getMessage());
        }


    }


}
