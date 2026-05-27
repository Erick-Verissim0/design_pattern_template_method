package br.edu.clinica.service;

public class RelatorioConsultaTemplate extends RelatorioTemplate {

  @Override
  protected void corpo() {
    System.out.println("[Service] Relatorio de consulta: total do dia, status e medicos.");
  }
}
