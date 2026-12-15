# EcoTrilha Ouro Branco

## Status do Projeto
Em desenvolvimento.

## Tecnologias Aplicadas
* **Linguagem de Programação:** Java (Java SE)
* **Interface Gráfica:** Java Swing
* **Banco de Dados:** MySQL
* **Integração e Persistência:** JDBC (Java Database Connectivity)
* **Versionamento e Hospedagem:** Git e GitHub

## Time de Desenvolvedores
* **Diego Rodrigues** — Desenvolvimento, modelagem de banco de dados e documentação.

## Objetivo do Software
O **EcoTrilha Ouro Branco** é uma aplicação *desktop* desenvolvida como Projeto Integrador para apoiar a gestão operacional, o controle de visitação e o monitoramento ambiental em áreas de conservação (como o Parque Estadual da Serra do Ouro Branco). O sistema visa substituir registos manuais por uma base de dados centralizada, garantindo maior rastreabilidade de visitantes nas trilhas e agilidade no registo de ocorrências em campo.

## Funcionalidades do Sistema (Requisitos)
* **Autenticação e Controle de Acesso:** Login de utilizadores com gestão de sessão (`SessaoUsuario`) e permissões por perfil.
* **Gestão de Visitantes:** Cadastro, consulta, edição e exclusão de visitantes (`TelaVisitantes`).
* **Gestão de Trilhas e Pontos de Monitoramento:** Registo e manutenção das trilhas e pontos estratégicos da unidade (`TelaTrilhas` e `TelaPontosMonitoramento`).
* **Controle de Check-in e Check-out:** Registo de entrada e saída de visitantes nas trilhas (`TelaCheckInOut`), permitindo acompanhar quem está ativo em campo.
* **Registo de Ocorrências e Incêndios:** Lançamento de ocorrências ambientais e focos de incêndio (`TelaOcorrencias` e `TelaRegistroIncendio`).
* **Relatórios Gerenciais:** Consulta consolidada de acessos e ocorrências registadas no sistema (`TelaRelatorios`).
* **Persistência em Banco de Dados:** Comunicação estruturada com o MySQL através do padrão DAO e conexão `ConexaoJDBC`.
