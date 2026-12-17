package services;

import models.Notificacao;
import java.util.List;

public class GerenciadorNotificacoes {

    public int enviarParaTodos(List<Notificacao> notificacoes, String mensagem, boolean urgente) {
        System.out.println("\n--- Disparando notificações: '" + mensagem + "' ---");
        for (Notificacao notificacao : notificacoes) {
            notificacao.enviar(mensagem, urgente);
        }
        System.out.println("--- Envio concluído ---\n");
        return notificacoes.size();
    }
}
