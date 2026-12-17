package services;

import models.Notificacao;
import models.NotificacaoEmail;
import models.NotificacaoSMS;

import java.util.List;

public class FabricaNotificacoes {
    public static List<Notificacao> criar() {
        return List.of(
            new NotificacaoEmail("joao@exemplo.com"),
            new NotificacaoEmail("maria@exemplo.com"),
            new NotificacaoSMS("+55 81 99999-0001"),
            new NotificacaoSMS("+55 81 99999-0002")
        );
    }
}
