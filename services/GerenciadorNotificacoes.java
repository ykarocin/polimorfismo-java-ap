package services;

import models.Notificacao;
import java.util.List;

public class GerenciadorNotificacoes {

    public void enviarParaTodos(List<Notificacao> notificacoes, String mensagem) {
        System.out.println("\n--- Disparando notificações: '" + mensagem + "' ---");
        for (Notificacao notificacao : notificacoes) {
            notificacao.enviar(mensagem);
        }
        System.out.println("--- Envio concluído ---\n");
    }
}
