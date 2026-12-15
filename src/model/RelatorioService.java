package model;

import dao.ConexaoJDBC;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RelatorioService {

    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Consulta no MySQL os visitantes com Check-in ativo (data_hora_saida IS NULL)
    public String obterRelatorioVisitantesAtivos() throws SQLException {
        StringBuilder sb = new StringBuilder();
        String dataGeracao = LocalDateTime.now().format(FORMATADOR_DATA);

        sb.append("=== RELATÓRIO DE VISITANTES ATIVOS NAS TRILHAS ===\n");
        sb.append("Gerado em: ").append(dataGeracao).append("\n");
        sb.append("Unidade: Parque Estadual Serra do Ouro Branco\n");
        sb.append("------------------------------------------------------------\n\n");

        String sql = "SELECT v.nome, v.cpf, v.contato_emergencia, t.nome_trilha, t.setor, r.data_hora_entrada "
                   + "FROM registros_acesso r "
                   + "INNER JOIN visitantes v ON r.id_visitante = v.id "
                   + "INNER JOIN trilhas t ON r.id_trilha = t.id "
                   + "WHERE r.data_hora_saida IS NULL "
                   + "ORDER BY r.data_hora_entrada ASC";

        int contador = 0;

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                contador++;
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");
                String emergencia = rs.getString("contato_emergencia");
                String trilha = rs.getString("nome_trilha");
                String setor = rs.getString("setor");
                Timestamp tsEntrada = rs.getTimestamp("data_hora_entrada");
                String entradaFormatada = (tsEntrada != null)
                        ? tsEntrada.toLocalDateTime().format(FORMATADOR_DATA)
                        : "Não registada";

                sb.append(contador).append(". Visitante: ").append(nome)
                  .append(" | CPF: ").append(cpf).append("\n")
                  .append("   Trilha: ").append(trilha).append(" (").append(setor).append(")\n")
                  .append("   Entrada: ").append(entradaFormatada)
                  .append(" | Emergência: ").append(emergencia != null ? emergencia : "Não informado")
                  .append("\n\n");
            }
        }

        if (contador == 0) {
            sb.append("Nenhum visitante ativo nas trilhas neste momento.\n\n");
        }

        sb.append("------------------------------------------------------------\n");
        sb.append("[Status: ").append(contador).append(" visitante(s) em percurso - Painel de Evacuação Atualizado]");

        return sb.toString();
    }

    // Consolida os Registos de Incêndio (R.I.) e as Ocorrências de Campo do MySQL
    public String obterRelatorioConsolidadoOcorrencias() throws SQLException {
        StringBuilder sb = new StringBuilder();
        String dataGeracao = LocalDateTime.now().format(FORMATADOR_DATA);

        sb.append("=== RELATÓRIO CONSOLIDADO DE OCORRÊNCIAS E R.I. ===\n");
        sb.append("Gerado em: ").append(dataGeracao).append("\n");
        sb.append("Unidade: Parque Estadual Serra do Ouro Branco\n");
        sb.append("============================================================\n\n");

        // 1. Secção de Registos de Incêndio (R.I.)
        sb.append(">> REGISTOS DE INCÊNDIO (R.I. - VALIDADOS PELA CHEFIA):\n\n");
        String sqlIncendios = "SELECT ri.id, p.nome_ponto, ri.data_abertura, ri.status, ri.relato_ocorrencia "
                            + "FROM registros_incendio ri "
                            + "INNER JOIN pontos_monitoramento p ON ri.id_ponto_monitoramento = p.id "
                            + "ORDER BY ri.data_abertura DESC";

        int totalIncendios = 0;

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sqlIncendios);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                totalIncendios++;
                int id = rs.getInt("id");
                String ponto = rs.getString("nome_ponto");
                Timestamp tsAbertura = rs.getTimestamp("data_abertura");
                String dataAbertura = (tsAbertura != null)
                        ? tsAbertura.toLocalDateTime().format(FORMATADOR_DATA)
                        : "-";
                String status = rs.getString("status");
                String relato = rs.getString("relato_ocorrencia");

                sb.append("- [R.I. #").append(id).append("] Ponto: ").append(ponto)
                  .append(" | Status: ").append(status).append("\n")
                  .append("  Data/Hora: ").append(dataAbertura).append("\n")
                  .append("  Relato: ").append(relato).append("\n\n");
            }
        }

        if (totalIncendios == 0) {
            sb.append("Nenhum Registo de Incêndio encontrado.\n\n");
        }

        // 2. Secção de Ocorrências Ambientais de Campo
        sb.append("------------------------------------------------------------\n");
        sb.append(">> OCORRÊNCIAS AMBIENTAIS DE CAMPO:\n\n");
        String sqlOcorrencias = "SELECT ro.id, p.nome_ponto, ro.data_ocorrencia, ro.descricao_ocorrencia, ro.status "
                              + "FROM registros_ocorrencia ro "
                              + "INNER JOIN pontos_monitoramento p ON ro.id_ponto_monitoramento = p.id "
                              + "ORDER BY ro.data_ocorrencia DESC";

        int totalOcorrencias = 0;

        try (Connection conn = ConexaoJDBC.conectar();
             PreparedStatement stmt = conn.prepareStatement(sqlOcorrencias);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                totalOcorrencias++;
                int id = rs.getInt("id");
                String ponto = rs.getString("nome_ponto");
                Timestamp tsOcorrencia = rs.getTimestamp("data_ocorrencia");
                String dataOcorrencia = (tsOcorrencia != null)
                        ? tsOcorrencia.toLocalDateTime().format(FORMATADOR_DATA)
                        : "-";
                String descricao = rs.getString("descricao_ocorrencia");
                String status = rs.getString("status");

                sb.append("- [Ocorrência #").append(id).append("] Local: ").append(ponto)
                  .append(" | Status: ").append(status).append("\n")
                  .append("  Data/Hora: ").append(dataOcorrencia).append("\n")
                  .append("  Descrição: ").append(descricao).append("\n\n");
            }
        }

        if (totalOcorrencias == 0) {
            sb.append("Nenhuma ocorrência de campo registada.\n\n");
        }

        sb.append("============================================================\n");
        sb.append("[Resumo: ").append(totalIncendios).append(" R.I.(s) e ")
          .append(totalOcorrencias).append(" ocorrência(s) consolidados do MySQL]");

        return sb.toString();
    }

    // Métodos mantidos para compatibilidade com chamadas de consola
    public void gerarRelatorioVisitantesAtivos() {
        try {
            System.out.println(obterRelatorioVisitantesAtivos());
        } catch (SQLException e) {
            System.err.println("Erro ao gerar relatório de visitantes ativos: " + e.getMessage());
        }
    }

    public void gerarRelatorioOcorrenciasCampo() {
        try {
            System.out.println(obterRelatorioConsolidadoOcorrencias());
        } catch (SQLException e) {
            System.err.println("Erro ao gerar relatório de ocorrências: " + e.getMessage());
        }
    }

    public void gerarRelatorioConsolidadoIncendios() {
        gerarRelatorioOcorrenciasCampo();
    }
}