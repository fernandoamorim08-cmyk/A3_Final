package controller;

import model.Consulta;
import model.Medico;
import model.Paciente;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Responsável por salvar e carregar consultas no banco de dados MySQL.
 * Substitui a versão anterior que usava arquivo CSV.
 *
 * Tabela necessária (execute uma vez no MySQL antes de rodar o sistema):
 *
 * CREATE DATABASE sistema_consultas;
 * USE sistema_consultas;
 *
 * CREATE TABLE consultas (
 *     id         INT AUTO_INCREMENT PRIMARY KEY,
 *     nome       VARCHAR(100) NOT NULL,
 *     horario    DATETIME     NOT NULL,
 *     categoria  VARCHAR(50)  NOT NULL,
 *     pac_nome   VARCHAR(100) NOT NULL,
 *     pac_email  VARCHAR(100) NOT NULL,
 *     pac_cpf    VARCHAR(14)  NOT NULL,
 *     pac_idade  INT          NOT NULL,
 *     med_nome   VARCHAR(100) NOT NULL,
 *     med_email  VARCHAR(100) NOT NULL,
 *     confirmada BOOLEAN      DEFAULT FALSE,
 *     cancelada  BOOLEAN      DEFAULT FALSE
 * );
 */
public class PersistenciaService {

    // ── SALVAR ───────────────────────────────────────────────────────────────

    /**
     * Insere uma nova consulta no banco de dados.
     */
    public void salvar(Consulta c) {
        String sql = """
                INSERT INTO consultas
                    (nome, horario, categoria,
                     pac_nome, pac_email, pac_cpf, pac_idade,
                     med_nome, med_email,
                     confirmada, cancelada)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getNome());
            stmt.setTimestamp(2, Timestamp.valueOf(c.getHorario()));
            stmt.setString(3, c.getCategoria());
            stmt.setString(4, c.getPaciente().getNome());
            stmt.setString(5, c.getPaciente().getEmail());
            stmt.setString(6, c.getPaciente().getCpf());
            stmt.setInt(7, c.getPaciente().getIdade());
            stmt.setString(8, c.getMedico().getNome());
            stmt.setString(9, c.getMedico().getEmail());
            stmt.setBoolean(10, c.isConfirmada());
            stmt.setBoolean(11, c.isCancelada());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("✗ Erro ao salvar consulta: " + e.getMessage());
        }
    }

    // ── ATUALIZAR ────────────────────────────────────────────────────────────

    /**
     * Atualiza o status (confirmada/cancelada) e horário de uma consulta existente.
     * Usa o nome + horário original como identificador.
     */
    public void atualizar(Consulta c) {
        String sql = """
                UPDATE consultas
                SET horario    = ?,
                    confirmada = ?,
                    cancelada  = ?
                WHERE pac_cpf = ? AND nome = ?
                """;

        try (Connection conn = ConexaoDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(c.getHorario()));
            stmt.setBoolean(2, c.isConfirmada());
            stmt.setBoolean(3, c.isCancelada());
            stmt.setString(4, c.getPaciente().getCpf());
            stmt.setString(5, c.getNome());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("✗ Erro ao atualizar consulta: " + e.getMessage());
        }
    }

    // ── CARREGAR ─────────────────────────────────────────────────────────────

    /**
     * Retorna todas as consultas salvas no banco.
     */
    public List<Consulta> carregar() {
        List<Consulta> lista = new ArrayList<>();
        String sql = "SELECT * FROM consultas ORDER BY horario";

        try (Connection conn = ConexaoDB.conectar();
             Statement stmt   = conn.createStatement();
             ResultSet rs     = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Paciente pac = new Paciente(
                        rs.getString("pac_nome"),
                        rs.getString("pac_email"),
                        rs.getString("pac_cpf"),
                        rs.getInt("pac_idade")
                );

                Medico med = new Medico(
                        rs.getString("med_nome"),
                        rs.getString("med_email"),
                        new ArrayList<>()
                );

                LocalDateTime horario = rs.getTimestamp("horario").toLocalDateTime();

                Consulta c = new Consulta(
                        rs.getString("nome"),
                        horario,
                        rs.getString("categoria"),
                        pac,
                        med
                );

                if (rs.getBoolean("confirmada")) c.confirmar();
                if (rs.getBoolean("cancelada"))  c.cancelar();

                lista.add(c);
            }

            System.out.println("✔ " + lista.size() + " consulta(s) carregada(s) do banco.");

        } catch (SQLException e) {
            System.out.println("✗ Erro ao carregar consultas: " + e.getMessage());
        }

        return lista;
    }
}
