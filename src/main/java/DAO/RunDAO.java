package DAO;

import model.Run;
import java.sql.*;

public class RunDAO {

    public void salvar(Run run) {
        String sql = "INSERT INTO run(player_id, area_atual, encontros, kills, " +
                     "moedas, tempo_segundos, boss_derrotado, morreu, pontuacao) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, run.getPlayerId());
            stmt.setInt(2, run.getAreaAtual());
            stmt.setInt(3, run.getEncontros());
            stmt.setInt(4, run.getKills());
            stmt.setInt(5, run.getMoedas());
            stmt.setInt(6, run.getTempoSegundos());
            stmt.setBoolean(7, run.isBossDerrotado());
            stmt.setBoolean(8, run.isMorreu());
            stmt.setInt(9, run.getPontuacao());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}