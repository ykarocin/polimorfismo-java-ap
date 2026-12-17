package models;

public class NotificacaoSMS implements Notificacao {
    private final String numero;

    public NotificacaoSMS(String numero) {
        this.numero = numero;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("[SMS]   Para: " + numero + " | Mensagem: " + mensagem);
    }
}
