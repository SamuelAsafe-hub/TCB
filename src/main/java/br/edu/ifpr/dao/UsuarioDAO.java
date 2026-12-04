package br.edu.ifpr.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.edu.ifpr.modelo.gest_Usuario.Usuario;

public class UsuarioDAO {

    public void insUsuar(Usuario usuario) throws SQLException {

        String sql = "INSERT INTO Usuario(nickname, senha) VALUES (?,?)";

        try (Connection conexao = Conexao.getInstancia().conectar();
                PreparedStatement prt = conexao.prepareStatement(sql)) {

            prt.setString(1, usuario.getNickname());
            prt.setString(2, usuario.getSenha());

            prt.executeUpdate();

        } catch (SQLException e) {
            throw new SQLException("Erro ao inserir usuário: " + e.getMessage(), e);
        }
    }

    //
    public boolean verificarLogin(String nickname, String senha) throws SQLException {

        String sql = "SELECT * FROM Usuario WHERE nickname = ? AND senha = ?";

        try (Connection conexao = Conexao.getInstancia().conectar();
                PreparedStatement prt = conexao.prepareStatement(sql)) {

            prt.setString(1, nickname);
            prt.setString(2, senha);

            try (var resultado = prt.executeQuery()) {

                return resultado.next();

            }

        } catch (SQLException e) {
            throw new SQLException("Erro ao verificar login: " + e.getMessage(), e);
        }
    }

    //
    public int buscarIdUsuario(String nickname, String senha) throws SQLException {

        String sql = "SELECT id_Usuario FROM Usuario WHERE nickname = ? AND senha = ?";

        try (Connection conexao = Conexao.getInstancia().conectar();
                PreparedStatement prt = conexao.prepareStatement(sql)) {

            prt.setString(1, nickname);
            prt.setString(2, senha);

            try (var resultado = prt.executeQuery()) {

                if (resultado.next()) {

                    return resultado.getInt("id_Usuario");

                }

                return 0;
            }

        } catch (SQLException e) {
            throw new SQLException("Erro ao buscar ID do usuário: " + e.getMessage(), e);
        }
    }
}