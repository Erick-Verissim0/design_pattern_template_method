package br.edu.clinica.service;

public abstract class RelatorioTemplate {

  public final void gerar() {
    cabecalho();
    corpo();
    rodape();
  }

  protected void cabecalho() {
    System.out.println("[Service] ============================");
  }

  protected abstract void corpo();

  protected void rodape() {
    System.out.println("[Service] ===== FIM DO RELATORIO =====");
  }
}
