import models.Notificacao;
import services.FabricaNotificacoes;
import services.GerenciadorNotificacoes;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Notificacao> notificacoes = FabricaNotificacoes.criar();

        GerenciadorNotificacoes gerenciador = new GerenciadorNotificacoes();
        gerenciador.enviarParaTodos(notificacoes, "Sua aula começa em 10 minutos!");
    }
}
