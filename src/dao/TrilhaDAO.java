package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Trilha;

public class TrilhaDAO {

    public boolean trilhaJaCadastrada(String nomeTrilha) throws SQLException {
        String sql = "SELECT id FROM trilhas WHERE nome_trilha = ?";
        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nomeTrilha);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void cadastrar(Trilha t) throws SQLException {
        String sql = "INSERT INTO trilhas (nome_trilha, dificuldade, setor) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, t.getNomeTrilha());
            stmt.setString(2, t.getDificuldade());
            stmt.setString(3, t.getSetor());
            stmt.executeUpdate();
        }
    }

    public List<Trilha> listarTodas() throws SQLException {
        List<Trilha> lista = new ArrayList<>();
        String sql = "SELECT id, nome_trilha, dificuldade, setor FROM trilhas ORDER BY nome_trilha";

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Trilha t = new Trilha();
                t.setId(rs.getInt("id"));
                t.setNomeTrilha(rs.getString("nome_trilha"));
                t.setDificuldade(rs.getString("dificuldade"));
                t.setSetor(rs.getString("setor"));
                lista.add(t);
            }
        }
        return lista;
    }
}