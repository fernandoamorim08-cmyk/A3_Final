package view;

import model.Medico;
import model.Paciente;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Coleta dados do usuário via terminal para operações de consulta.
 * Não executa nenhuma lógica de negócio — só lê e valida entrada.
 */
public class ConsultaView {
    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private final Scanner sc = new Scanner(System.in);

    public String lerNome() {
        System.out.print("\nNome da consulta: ");
        return sc.nextLine();
    }

    public String lerCategoria() {
        System.out.print("Categoria (ex: Rotina, Urgência): ");
        return sc.nextLine();
    }

    public LocalDateTime lerHorario() {
        System.out.print("Horário (formato: 2026-05-10T10:00): ");
        String entrada = sc.nextLine().trim();
        try {
            return LocalDateTime.parse(entrada, FMT);
        } catch (DateTimeParseException e) {
            System.out.println("✗ Formato de data inválido. Use: yyyy-MM-ddTHH:mm");
            return null;
        }
    }

    public Paciente lerPaciente() {
        System.out.println("\n[Dados do Paciente]");
        System.out.print("Nome: ");  String nome  = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("CPF: ");   String cpf   = sc.nextLine();
        System.out.print("Idade: ");
        int idade = Integer.parseInt(sc.nextLine().trim());
        return new Paciente(nome, email, cpf, idade);
    }

    public Medico lerMedico(LocalDateTime horario) {
        System.out.println("\n[Dados do Médico]");
        System.out.print("Nome: ");  String nome  = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        return new Medico(nome, email, List.of(horario.toString()));
    }

    public int lerIndice(String acao) {
        System.out.print("\nNúmero da consulta a " + acao + ": ");
        while (!sc.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            sc.next();
        }
        int idx = sc.nextInt();
        sc.nextLine(); // consumir \n
        return idx;
    }
}
