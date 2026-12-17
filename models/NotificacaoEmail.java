package models;

public class NotificacaoEmail implements Notificacao {
    private final String destinatario;

    public NotificacaoEmail(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("[EMAIL] Para: " + destinatario + " | Mensagem: " + mensagem);
    }
}
