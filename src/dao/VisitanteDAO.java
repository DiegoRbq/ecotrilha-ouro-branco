package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Visitante;

public class VisitanteDAO {

    // Verifica se o CPF já existe no banco (Regra de Negócio: impedir CPF duplicado)
    public boolean cpfJaCadastrado(String cpf) throws SQLException {
        String sql = "SELECT id FROM visitantes WHERE cpf = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    // Verifica CPF duplicado ao editar um visitante existente
    public boolean cpfJaCadastradoOutroId(String cpf, int idIgnorar) throws SQLException {
        String sql = "SELECT id FROM visitantes WHERE cpf = ? AND id <> ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.setInt(2, idIgnorar);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void cadastrar(Visitante v) throws SQLException {
        String sql = "INSERT INTO visitantes (nome, cpf, telefone, contato_emergencia, placa_veiculo, cnh_condutor) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getCpf());
            stmt.setString(3, v.getTelefone());
            stmt.setString(4, v.getContatoEmergencia());
            stmt.setString(5, v.getPlacaVeiculo());
            stmt.setString(6, v.getCnhCondutor());
            stmt.executeUpdate();
        }
    }

    public List<Visitante> listarTodos() throws SQLException {
        List<Visitante> lista = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, telefone, contato_emergencia, placa_veiculo, cnh_condutor "
                   + "FROM visitantes ORDER BY nome";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Visitante v = new Visitante();
                v.setId(rs.getInt("id"));
                v.setNome(rs.getString("nome"));
                v.setCpf(rs.getString("cpf"));
                v.setTelefone(rs.getString("telefone"));
                v.setContatoEmergencia(rs.getString("contato_emergencia"));
                v.setPlacaVeiculo(rs.getString("placa_veiculo"));
                v.setCnhCondutor(rs.getString("cnh_condutor"));
                lista.add(v);
            }
        }
        return lista;
    }

    public List<Visitante> buscarPorNomeOuCpf(String termo) throws SQLException {
        List<Visitante> lista = new ArrayList<>();
        String sql = "SELECT id, nome, cpf, telefone, contato_emergencia, placa_veiculo, cnh_condutor "
                   + "FROM visitantes WHERE nome LIKE ? OR cpf LIKE ? ORDER BY nome";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String filtro = "%" + termo + "%";
            stmt.setString(1, filtro);
            stmt.setString(2, filtro);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Visitante v = new Visitante();
                    v.setId(rs.getInt("id"));
                    v.setNome(rs.getString("nome"));
                    v.setCpf(rs.getString("cpf"));
                    v.setTelefone(rs.getString("telefone"));
                    v.setContatoEmergencia(rs.getString("contato_emergencia"));
                    v.setPlacaVeiculo(rs.getString("placa_veiculo"));
                    v.setCnhCondutor(rs.getString("cnh_condutor"));
                    lista.add(v);
                }
            }
        }
        return lista;
    }

    public void atualizar(Visitante v) throws SQLException {
        String sql = "UPDATE visitantes SET nome = ?, cpf = ?, telefone = ?, contato_emergencia = ?, "
                   + "placa_veiculo = ?, cnh_condutor = ? WHERE id = ?";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getNome());
            stmt.setString(2, v.getCpf());
            stmt.setString(3, v.getTelefone());
            stmt.setString(4, v.getContatoEmergencia());
            stmt.setString(5, v.getPlacaVeiculo());
            stmt.setString(6, v.getCnhCondutor());
            stmt.setInt(7, v.getId());
            stmt.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM visitantes WHERE id = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}