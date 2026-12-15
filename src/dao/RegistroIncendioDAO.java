package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.RegistroIncendio;

public class RegistroIncendioDAO {

    // Procura o ID do ponto de monitoramento correspondente ao setor/local informado
    public Integer buscarIdPontoPorSetor(String setor) throws SQLException {
        String sqlBusca = "SELECT id FROM pontos_monitoramento "
                        + "WHERE LOWER(nome_ponto) LIKE LOWER(?) OR LOWER(descricao) LIKE LOWER(?) "
                        + "ORDER BY id ASC LIMIT 1";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sqlBusca)) {
            String filtro = "%" + setor.trim() + "%";
            stmt.setString(1, filtro);
            stmt.setString(2, filtro);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        // Caso seja informado um setor genérico, vincula ao primeiro ponto cadastrado para manter a integridade da chave estrangeira
        String sqlPadrao = "SELECT id FROM pontos_monitoramento ORDER BY id ASC LIMIT 1";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sqlPadrao);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("id");
            }
        }

        return null;
    }

    // Grava o Registo de Incêndio (R.I.) oficial no MySQL
    public void emitir(RegistroIncendio ri) throws SQLException {
        String sql = "INSERT INTO registros_incendio (id_ponto_monitoramento, data_abertura, status, relato_ocorrencia, emitido_por_chefia) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ri.getIdPontoMonitoramento());
            stmt.setTimestamp(2, Timestamp.valueOf(ri.getDataAbertura()));
            stmt.setString(3, ri.getStatus());
            stmt.setString(4, ri.getRelatoOcorrencia());
            stmt.setBoolean(5, ri.isEmitidoPorChefia());
            stmt.executeUpdate();
        }
    }

    // Lista todos os Registos de Incêndio do mais recente para o mais antigo
    public List<RegistroIncendio> listarTodos() throws SQLException {
        List<RegistroIncendio> lista = new ArrayList<>();
        String sql = "SELECT id, id_ponto_monitoramento, data_abertura, status, relato_ocorrencia, emitido_por_chefia "
                   + "FROM registros_incendio ORDER BY data_abertura DESC";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                RegistroIncendio ri = new RegistroIncendio();
                ri.setId(rs.getInt("id"));
                ri.setIdPontoMonitoramento(rs.getInt("id_ponto_monitoramento"));
                Timestamp ts = rs.getTimestamp("data_abertura");
                if (ts != null) {
                    ri.setDataAbertura(ts.toLocalDateTime());
                }
                ri.setStatus(rs.getString("status"));
                ri.setRelatoOcorrencia(rs.getString("relato_ocorrencia"));
                ri.setEmitidoPorChefia(rs.getBoolean("emitido_por_chefia"));
                lista.add(ri);
            }
        }
        return lista;
    }
    
    
    public boolean encerrarPorCodigo(String codigoRi) throws SQLException {
        String sql = "UPDATE registros_incendio SET status = 'Encerrado' "
                   + "WHERE relato_ocorrencia LIKE ? AND status = 'Em Combate'";
        try (java.sql.Connection conn = ConexaoJDBC.conectar();
             java.sql.PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + codigoRi + "%");
            return stmt.executeUpdate() > 0;
        }
    }
}