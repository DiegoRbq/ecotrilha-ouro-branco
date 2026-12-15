package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.PontoMonitoramento;

public class PontoMonitoramentoDAO {

    // Verifica se já existe um ponto com o mesmo nome na base de dados
    public boolean pontoJaCadastrado(String nomePonto) throws SQLException {
        String sql = "SELECT id FROM pontos_monitoramento WHERE LOWER(TRIM(nome_ponto)) = LOWER(?)";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomePonto.trim());
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Grava um novo ponto de monitoramento no MySQL
    public void cadastrar(PontoMonitoramento p) throws SQLException {
        String sql = "INSERT INTO pontos_monitoramento (nome_ponto, descricao, tipo_recurso) VALUES (?, ?, ?)";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNomePonto());
            stmt.setString(2, p.getDescricao());
            stmt.setString(3, p.getTipoRecurso());
            stmt.executeUpdate();
        }
    }

    // Lista todos os pontos de monitoramento ordenados pelo nome
    public List<PontoMonitoramento> listarTodos() throws SQLException {
        List<PontoMonitoramento> lista = new ArrayList<>();
        String sql = "SELECT id, nome_ponto, descricao, tipo_recurso FROM pontos_monitoramento ORDER BY nome_ponto";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PontoMonitoramento p = new PontoMonitoramento();
                p.setId(rs.getInt("id"));
                p.setNomePonto(rs.getString("nome_ponto"));
                p.setDescricao(rs.getString("descricao"));
                p.setTipoRecurso(rs.getString("tipo_recurso"));
                lista.add(p);
            }
        }
        return lista;
    }
}