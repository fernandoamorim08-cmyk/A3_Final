package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Consulta {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private String nome;
    private LocalDateTime horario;
    private String categoria;
    private Paciente paciente;
    private Medico medico;
    private boolean confirmada;
    private boolean cancelada;

    public Consulta(String nome, LocalDateTime horario, String categoria,
                    Paciente paciente, Medico medico) {
        this.nome = nome;
        this.horario = horario;
        this.categoria = categoria;
        this.paciente = paciente;
        this.medico = medico;
        this.confirmada = false;
        this.cancelada = false;
    }

    // Getters
    public String getNome()           { return nome; }
    public LocalDateTime getHorario() { return horario; }
    public String getCategoria()      { return categoria; }
    public Paciente getPaciente()     { return paciente; }
    public Medico getMedico()         { return medico; }
    public boolean isConfirmada()     { return confirmada; }
    public boolean isCancelada()      { return cancelada; }

    // Ações
    public void confirmar()  { this.confirmada = true; }
    public void cancelar()   { this.cancelada = true; }
    public void reagendar(LocalDateTime novoHorario) {
        this.horario = novoHorario;
        this.confirmada = false;
    }

    // Serialização para CSV
    public String toCSV() {
        return String.join(";",
                nome,
                horario.toString(),
                categoria,
                paciente.getNome(),
                paciente.getEmail(),
                paciente.getCpf(),
                String.valueOf(paciente.getIdade()),
                medico.getNome(),
                medico.getEmail(),
                String.valueOf(confirmada),
                String.valueOf(cancelada)
        );
    }

    @Override
    public String toString() {
        String status = cancelada ? "CANCELADA" : (confirmada ? "CONFIRMADA" : "PENDENTE");
        return String.format("[%s] %s | %s | Paciente: %s | Médico: %s | %s",
                status, nome, horario.format(FORMATTER),
                paciente.getNome(), medico.getNome(), categoria);
    }
}
