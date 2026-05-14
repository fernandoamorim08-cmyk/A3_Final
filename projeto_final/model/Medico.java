package model;

import java.util.List;

public class Medico extends Usuario {
    private List<String> horariosDisponiveis;

    public Medico(String nome, String email, List<String> horarios) {
        super(nome, email);
        this.horariosDisponiveis = horarios;
    }

    public List<String> getHorariosDisponiveis() { return horariosDisponiveis; }

    @Override
    public String toString() {
        return nome + " | Horários: " + horariosDisponiveis;
    }
}
