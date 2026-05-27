package br.edu.clinica.service;

public class RelatorioService {

  private final RelatorioTemplate relatorioConsulta = new RelatorioConsultaTemplate();
  private final RelatorioTemplate relatorioPrescricao = new RelatorioPrescricaoTemplate();

    public void gerarRelatorioConsulta(){
      relatorioConsulta.gerar();
    }

    public void gerarRelatorioPrescricao() {
      relatorioPrescricao.gerar();
    }
}
