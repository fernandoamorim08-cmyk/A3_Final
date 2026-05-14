package controller;

import model.Consulta;
import model.Medico;
import model.Paciente;
import view.ConsultaView;
import view.ListagemView;
import view.MenuView;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Coordena a comunicação entre View e Services.
 * Recebe dados da View, chama a lógica correta e devolve o resultado.
 */
public class ConsultaController {
    private final ConsultaService consultaService   = new ConsultaService();
    private final NotificacaoService notificacao    = new NotificacaoService();
    private final MenuView menuView                 = new MenuView();
    private final ConsultaView consultaView         = new ConsultaView();
    private final ListagemView listagemView         = new ListagemView();

    /** Loop principal da aplicação. */
    public void iniciar() {
        int opcao;
        do {
            menuView.exibir();
            opcao = menuView.lerOpcao();

            switch (opcao) {
                case 1 -> agendar();
                case 2 -> listar();
                case 3 -> confirmar();
                case 4 -> cancelar();
                case 5 -> reagendar();
                case 6 -> notificar();
                case 0 -> System.out.println("Encerrando sistema. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ── AÇÕES ────────────────────────────────────────────────────────────────

    private void agendar() {
        String nome       = consultaView.lerNome();
        String categoria  = consultaView.lerCategoria();
        LocalDateTime dt  = consultaView.lerHorario();
        if (dt == null) return;

        Paciente paciente = consultaView.lerPaciente();
        Medico medico     = consultaView.lerMedico(dt);

        Consulta c = new Consulta(nome, dt, categoria, paciente, medico);
        consultaService.adicionarConsulta(c);
        System.out.println("✔ Consulta agendada com sucesso!");
    }

    private void listar() {
        consultaService.ordenarPorHorario();
        List<Consulta> lista = consultaService.listarConsultas();
        listagemView.exibir(lista);
    }

    private void confirmar() {
        listar();
        int idx = consultaView.lerIndice("confirmar");
        boolean ok = consultaService.confirmarConsulta(idx);
        System.out.println(ok
                ? "✔ Consulta confirmada!"
                : "✗ Não foi possível confirmar (já confirmada, cancelada ou índice inválido).");
    }

    private void cancelar() {
        listar();
        int idx = consultaView.lerIndice("cancelar");
        boolean ok = consultaService.cancelarConsulta(idx);
        System.out.println(ok
                ? "✔ Consulta cancelada."
                : "✗ Não foi possível cancelar (já cancelada ou índice inválido).");
    }

    private void reagendar() {
        listar();
        int idx          = consultaView.lerIndice("reagendar");
        LocalDateTime dt = consultaView.lerHorario();
        if (dt == null) return;

        boolean ok = consultaService.reagendarConsulta(idx, dt);
        System.out.println(ok
                ? "✔ Consulta reagendada. Nova confirmação será necessária."
                : "✗ Não foi possível reagendar (cancelada ou índice inválido).");
    }

    private void notificar() {
        String resultado = notificacao.verificarConsultas(consultaService.listarConsultas());
        System.out.println("\n" + resultado);
    }
}
