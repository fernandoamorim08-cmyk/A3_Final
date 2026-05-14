package view;

import java.util.Scanner;

/**
 * Responsável por exibir o menu principal e capturar a opção do usuário.
 * Não contém nenhuma lógica de negócio.
 */
public class MenuView {
    private final Scanner sc = new Scanner(System.in);

    public void exibir() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   SISTEMA DE CONSULTAS       ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║ 1. Agendar consulta          ║");
        System.out.println("║ 2. Listar consultas          ║");
        System.out.println("║ 3. Confirmar consulta        ║");
        System.out.println("║ 4. Cancelar consulta         ║");
        System.out.println("║ 5. Reagendar consulta        ║");
        System.out.println("║ 6. Verificar notificações    ║");
        System.out.println("║ 0. Sair                      ║");
        System.out.println("╚══════════════════════════════╝");
    }

    public int lerOpcao() {
        System.out.print("Escolha: ");
        while (!sc.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            sc.next();
        }
        int opcao = sc.nextInt();
        sc.nextLine(); // consumir \n
        return opcao;
    }
}
