package controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Responsável por gerenciar a conexão com o banco de dados MySQL.
 * Altere as constantes URL, USUARIO e SENHA conforme sua configuração local.
 */
public class ConexaoDB {

    private static final String URL      = "jdbc:mysql://localhost:3306/sistema_consultas";
    private static final String USUARIO  = "root";
    private static final String SENHA    = "123456"; // ← troque pela sua senha do MySQL

    /**
     * Abre e retorna uma conexão com o banco.
     * Sempre use dentro de um try-with-resources para fechar automaticamente.
     */
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    /**
     * Testa se a conexão com o banco está funcionando.
     * Útil para chamar no Main antes de iniciar o sistema.
     */
    public static boolean testarConexao() {
        try (Connection conn = conectar()) {
            System.out.println("✔ Conexão com MySQL estabelecida com sucesso!");
            return true;
        } catch (SQLException e) {
            System.out.println("✗ Erro ao conectar ao MySQL: " + e.getMessage());
            System.out.println("  Verifique se o MySQL está rodando e se a senha está correta.");
            return false;
        }
    }
}
