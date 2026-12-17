package services;

import java.util.ArrayList;
import java.util.List;

public class HistoricoEnvios {
    private final List<String> registros = new ArrayList<>();

    public void registrar(String mensagem, int quantidade) {
        registros.add(mensagem + " (" + quantidade + ")");
        System.out.println("[HISTÓRICO] '" + mensagem + "' enviada para " + quantidade + " destinatário(s)");
    }
}
