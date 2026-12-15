package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import model.RegistroAcesso;

public class RegistroAcessoDAO {

    // Procura o ID do visitante pelo CPF
    public Integer buscarIdVisitantePorCpf(String cpf) throws SQLException {
        String sql = "SELECT id FROM visitantes WHERE cpf = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return null;
    }

    // Procura o nome do visitante pelo CPF para exibir na confirmação
    public String buscarNomeVisitantePorCpf(String cpf) throws SQLException {
        String sql = "SELECT nome FROM visitantes WHERE cpf = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nome");
                }
            }
        }
        return "";
    }

    // Procura o ID da trilha pelo nome (ignorando maiúsculas/minúsculas)
    public Integer buscarIdTrilhaPorNome(String nomeTrilha) throws SQLException {
        String sql = "SELECT id FROM trilhas WHERE LOWER(TRIM(nome_trilha)) = LOWER(?)";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeTrilha.trim());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return null;
    }

    // Verifica se o visitante já tem uma entrada em aberto (sem check-out)
    public boolean visitanteComCheckInAberto(int idVisitante) throws SQLException {
        String sql = "SELECT id FROM registros_acesso WHERE id_visitante = ? AND data_hora_saida IS NULL";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idVisitante);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Grava o Check-in (entrada) na base de dados
    public void registrarCheckIn(RegistroAcesso reg) throws SQLException {
        String sql = "INSERT INTO registros_acesso (id_visitante, id_trilha, data_hora_entrada, data_hora_saida) "
                   + "VALUES (?, ?, ?, NULL)";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reg.getIdVisitante());
            stmt.setInt(2, reg.getIdTrilha());
            stmt.setTimestamp(3, Timestamp.valueOf(reg.getDataHoraEntrada()));
            stmt.executeUpdate();
        }
    }

    // Procura o ID do registo de entrada em aberto para o visitante e trilha informados
    public Integer buscarCheckInAbertoId(int idVisitante, int idTrilha) throws SQLException {
        String sql = "SELECT id FROM registros_acesso "
                   + "WHERE id_visitante = ? AND id_trilha = ? AND data_hora_saida IS NULL "
                   + "ORDER BY data_hora_entrada DESC LIMIT 1";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idVisitante);
            stmt.setInt(2, idTrilha);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return null;
    }

    // Atualiza o registo com a data/hora de saída (Check-out)
    public void registrarCheckOut(int idRegistro, LocalDateTime dataHoraSaida) throws SQLException {
        String sql = "UPDATE registros_acesso SET data_hora_saida = ? WHERE id = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTimestamp(1, Timestamp.valueOf(dataHoraSaida));
            stmt.setInt(2, idRegistro);
            stmt.executeUpdate();
        }
    }
}