package controller;

import model.Consulta;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Regras de negócio relacionadas às consultas.
 * Não conhece View nem Scanner — só manipula objetos do model.
 */
public class ConsultaService {
    private List<Consulta> consultas = new ArrayList<>();
    private final PersistenciaService persistencia = new PersistenciaService();

    public ConsultaService() {
        this.consultas = persistencia.carregar();
    }

    // ── CRUD ─────────────────────────────────────────────────────────────────

    public void adicionarConsulta(Consulta c) {
        consultas.add(c);
        persistencia.salvar(c);       // insere só a nova consulta no banco
    }

    public List<Consulta> listarConsultas() {
        return consultas;
    }

    public void ordenarPorHorario() {
        consultas.sort(Comparator.comparing(Consulta::getHorario));
    }

    public boolean confirmarConsulta(int indice) {
        if (indiceInvalido(indice)) return false;
        Consulta c = consultas.get(indice);
        if (c.isCancelada() || c.isConfirmada()) return false;
        c.confirmar();
        persistencia.atualizar(c);    // atualiza só o registro alterado
        return true;
    }

    public boolean cancelarConsulta(int indice) {
        if (indiceInvalido(indice)) return false;
        Consulta c = consultas.get(indice);
        if (c.isCancelada()) return false;
        c.cancelar();
        persistencia.atualizar(c);    // atualiza só o registro alterado
        return true;
    }

    public boolean reagendarConsulta(int indice, LocalDateTime novoHorario) {
        if (indiceInvalido(indice)) return false;
        Consulta c = consultas.get(indice);
        if (c.isCancelada()) return false;
        c.reagendar(novoHorario);
        persistencia.atualizar(c);    // atualiza só o registro alterado
        return true;
    }

    // ── UTILITÁRIO ───────────────────────────────────────────────────────────

    private boolean indiceInvalido(int i) {
        return i < 0 || i >= consultas.size();
    }
}
