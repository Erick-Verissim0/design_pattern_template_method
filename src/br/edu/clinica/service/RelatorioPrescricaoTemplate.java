package br.edu.clinica.service;

public class RelatorioPrescricaoTemplate extends RelatorioTemplate {

  @Override
  protected void corpo() {
    System.out.println("[Service] Relatorio de prescricao: itens, frequencia e duracao.");
  }
}
