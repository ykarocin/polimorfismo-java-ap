package models;

public class NotificacaoSMS implements Notificacao {
    private final String numero;

    public NotificacaoSMS(String numero) {
        this.numero = numero;
    }

    @Override
    public void enviar(String mensagem, boolean urgente) {
        String prefixo = urgente ? "URGENTE: " : "";
        System.out.println("[SMS]   Para: " + numero + " | Mensagem: " + prefixo + mensagem);
    }
}
