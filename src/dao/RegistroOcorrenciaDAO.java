package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.RegistroOcorrencia;

public class RegistroOcorrenciaDAO {

    // Procura o ID do ponto de monitoramento pelo nome cadastrado
    public Integer buscarIdPontoPorNome(String nomePonto) throws SQLException {
        String sql = "SELECT id FROM pontos_monitoramento WHERE LOWER(TRIM(nome_ponto)) = LOWER(?)";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomePonto.trim());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return null;
    }

    // Grava uma nova ocorrência ambiental na base de dados
    public void registrar(RegistroOcorrencia reg) throws SQLException {
        String sql = "INSERT INTO registros_ocorrencia (id_ponto_monitoramento, data_ocorrencia, descricao_ocorrencia, status) "
                   + "VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, reg.getIdPontoMonitoramento());
            stmt.setTimestamp(2, Timestamp.valueOf(reg.getDataOcorrencia()));
            stmt.setString(3, reg.getDescricaoOcorrencia());
            stmt.setString(4, reg.getStatus());
            stmt.executeUpdate();
        }
    }

    // Lista todas as ocorrências registadas da mais recente para a mais antiga
    public List<RegistroOcorrencia> listarTodas() throws SQLException {
        List<RegistroOcorrencia> lista = new ArrayList<>();
        String sql = "SELECT id, id_ponto_monitoramento, data_ocorrencia, descricao_ocorrencia, status "
                   + "FROM registros_ocorrencia ORDER BY data_ocorrencia DESC";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                RegistroOcorrencia reg = new RegistroOcorrencia();
                reg.setId(rs.getInt("id"));
                reg.setIdPontoMonitoramento(rs.getInt("id_ponto_monitoramento"));
                Timestamp ts = rs.getTimestamp("data_ocorrencia");
                if (ts != null) {
                    reg.setDataOcorrencia(ts.toLocalDateTime());
                }
                reg.setDescricaoOcorrencia(rs.getString("descricao_ocorrencia"));
                reg.setStatus(rs.getString("status"));
                lista.add(reg);
            }
        }
        return lista;
    }
    // Lista ocorrências formatadas com o nome do ponto para exibição na JTable
    public List<Object[]> listarParaTabela() throws SQLException {
        List<Object[]> linhas = new ArrayList<>();
        String sql = "SELECT o.id, p.nome_ponto, o.data_ocorrencia, o.descricao_ocorrencia, o.status "
                   + "FROM registros_ocorrencia o "
                   + "LEFT JOIN pontos_monitoramento p ON o.id_ponto_monitoramento = p.id "
                   + "ORDER BY o.data_ocorrencia DESC";

        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String ponto = rs.getString("nome_ponto");
                Timestamp ts = rs.getTimestamp("data_ocorrencia");
                String dataHora = (ts != null) ? ts.toLocalDateTime().format(fmt) : "";
                String descricao = rs.getString("descricao_ocorrencia");
                String status = rs.getString("status");

                linhas.add(new Object[]{id, ponto != null ? ponto : "Não informado", dataHora, descricao, status});
            }
        }
        return linhas;
    }

    // Atualiza o status de uma ocorrência selecionada para 'Concluída'
    public boolean concluirPorId(int id) throws SQLException {
        String sql = "UPDATE registros_ocorrencia SET status = 'Concluída' WHERE id = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
}