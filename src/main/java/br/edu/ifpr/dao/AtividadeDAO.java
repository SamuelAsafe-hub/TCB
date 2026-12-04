package br.edu.ifpr.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import br.edu.ifpr.modelo.gest_Atividade.Atividade;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AtividadeDAO {

    public void inserirAtividade(Atividade atividade) throws SQLException {

        String sql = "INSERT INTO Atividade (id_Usuario, descricao, data_Atividade, horario, duracao) VALUES (?,?,?,?,?);";

        Connection conexao = null;
        PreparedStatement prt = null;

        try {

            conexao = Conexao.getInstancia().conectar();
            prt = conexao.prepareStatement(sql);
            prt.setInt(1, atividade.getId_Usuario());
            prt.setString(2, atividade.getDescricao());
            prt.setDate(3, atividade.getData_Atividade());
            prt.setTime(4, atividade.getHorario());
            prt.setTime(5, atividade.getDuracao());

            prt.executeUpdate();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        } finally {

            prt.close();
            conexao.close();

        }

    }

    public List<Atividade> listarAtividadesPorUsuario(int idUsuario) throws SQLException {

        // Lista que armazenará as atividades encontradas
        List<Atividade> atividades = new ArrayList<>();

        // Consulta SQL para buscar atividades de um usuário
        String sql = """
                    SELECT *
                    FROM Atividade
                    WHERE id_Usuario = ?
                    ORDER BY data_Atividade DESC, horario DESC
                """;

        // Conecta ao banco e executa a consulta
        try (
                Connection conexao = Conexao.getInstancia().conectar();

                PreparedStatement stmt = conexao.prepareStatement(sql)) {

            // Preenche o ? com o ID do usuário
            stmt.setInt(1, idUsuario);

            // Executa a consulta
            try (ResultSet rs = stmt.executeQuery()) {

                // Percorre todos os resultados encontrados
                while (rs.next()) {

                    // Cria um objeto para representar a atividade
                    Atividade atividade = new Atividade();

                    // Preenche os dados da atividade
                    atividade.setId_Atividade(rs.getInt("id_Atividade"));
                    atividade.setId_Usuario(rs.getInt("id_Usuario"));
                    atividade.setDescricao(rs.getString("descricao"));
                    atividade.setData_Atividade(rs.getDate("data_Atividade"));
                    atividade.setHorario(rs.getTime("horario"));
                    atividade.setDuracao(rs.getTime("duracao"));

                    // Adiciona a atividade na lista
                    atividades.add(atividade);
                }
            }
        }

        // Retorna todas as atividades encontradas
        return atividades;
    }

}
