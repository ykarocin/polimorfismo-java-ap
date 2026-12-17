import models.Notificacao;
import services.FabricaNotificacoes;
import services.GerenciadorNotificacoes;
import services.HistoricoEnvios;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Notificacao> notificacoes = FabricaNotificacoes.criar();

        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();
        String mensagem = "Sua aula começa em 10 minutos!";
        int enviadas = gerenciador.enviarParaTodos(notificacoes, mensagem, true);

        HistoricoEnvios historico = new HistoricoEnvios();
        historico.registrar(mensagem, enviadas);
    }
}
