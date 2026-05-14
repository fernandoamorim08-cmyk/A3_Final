package controller;

import model.Consulta;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Verifica consultas que precisam de confirmação urgente.
 * Não imprime diretamente — retorna as mensagens para a View exibir.
 */
public class NotificacaoService {

    public String verificarConsultas(List<Consulta> consultas) {
        LocalDateTime agora = LocalDateTime.now();
        StringBuilder sb = new StringBuilder();

        for (Consulta c : consultas) {
            if (c.isCancelada()) continue;
            if (c.getHorario().minusDays(1).isBefore(agora) && !c.isConfirmada()) {
                sb.append("⚠  Confirmação pendente: ").append(c).append("\n");
            }
        }

        if (sb.isEmpty()) {
            return "✔ Nenhuma consulta pendente de confirmação.";
        }

        return sb.toString().trim();
    }
}
