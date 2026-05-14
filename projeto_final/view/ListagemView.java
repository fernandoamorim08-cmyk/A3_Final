package view;

import model.Consulta;

import java.util.List;

/**
 * Responsável por formatar e exibir a lista de consultas no terminal.
 */
public class ListagemView {

    public void exibir(List<Consulta> consultas) {
        System.out.println("\n--- CONSULTAS AGENDADAS ---");

        if (consultas.isEmpty()) {
            System.out.println("Nenhuma consulta cadastrada.");
            return;
        }

        for (int i = 0; i < consultas.size(); i++) {
            System.out.printf("[%d] %s%n", i, consultas.get(i));
        }
    }
}
