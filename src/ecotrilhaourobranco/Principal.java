package ecotrilhaourobranco;

import model.Visitante;
import model.Usuario;
import model.RelatorioService;

public class Principal {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  ECOTRILHA OURO BRANCO v2.0 - PROTÓTIPO ETAPA 1  ");
        System.out.println("==================================================\n");

        // 1. Protótipo de Controle de Usuários e Perfis (Documentação v2.0)
        Usuario operador = new Usuario(1, "Carlos: Portaria", "carlos.op", "1234", "Operador");
        Usuario admin = new Usuario(2, "Guarda: Silva", "silva.adm", "admin123", "Administrador");
        Usuario diretor = new Usuario(3, "Chefia IEF:", "diretor.chefia", "chefia99", "Diretor/Gestor Geral");

        System.out.println("[LOG] Usuários do Sistema Carregados:");
        System.out.println(" - " + operador.getNome() + " | Perfil: " + operador.getPerfil());
        System.out.println(" - " + admin.getNome() + " | Perfil: " + admin.getPerfil());
        System.out.println(" - " + diretor.getNome() + " | Perfil: " + diretor.getPerfil());
        System.out.println("--------------------------------------------------");

        // 2. Protótipo de Cadastro / Instanciação de Visitante com Veículo (RF001)
        Visitante v1 = new Visitante();
        v1.setId(1);
        v1.setNome("Diego Rodrigues");
        v1.setCpf("123.456.789-00");
        v1.setTelefone("(31) 99888-7766");
        v1.setContatoEmergencia("(31) 91122-3344");
        v1.setPlacaVeiculo("ABC-1D23");
        v1.setCnhCondutor("12345678900");

        System.out.println("[LOG] Visitante cadastrado com sucesso por " + operador.getNome() + ":");
        System.out.println(" - Nome: " + v1.getNome());
        System.out.println(" - CPF: " + v1.getCpf());
        System.out.println(" - Veículo (Placa): " + v1.getPlacaVeiculo());
        System.out.println(" - CNH Condutor: " + v1.getCnhCondutor());
        System.out.println("--------------------------------------------------");

        // 3. Protótipo do Serviço de Relatórios e Evacuação (RF007)
        RelatorioService relatorio = new RelatorioService();
        relatorio.gerarRelatorioVisitantesAtivos();
        
        System.out.println("\n==================================================");
        System.out.println("  ETAPA 1 VALIDADA E ATUALIZADA COM SUCESSO!      ");
        System.out.println("==================================================");
    }
}