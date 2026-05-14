import controller.ConexaoDB;
import controller.ConsultaController;

/**
 * Ponto de entrada da aplicação.
 * Testa a conexão com o banco antes de iniciar o sistema.
 */
public class Main {
    public static void main(String[] args) {
        if (!ConexaoDB.testarConexao()) {
            System.out.println("Sistema encerrado por falha na conexão.");
            return;
        }
        new ConsultaController().iniciar();
    }
}
