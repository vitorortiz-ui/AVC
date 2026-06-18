package DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RankingDAO {

    public void salvar(int playerId, int pontuacao, int kills, int bossesDerrotados) {
        String sql = "INSERT INTO ranking(player_id, pontuacao, kills, bosses_derrotados) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, playerId);
            stmt.setInt(2, pontuacao);
            stmt.setInt(3, kills);
            stmt.setInt(4, bossesDerrotados);

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   public List<String> buscarTop10() {
    List<String> ranking = new ArrayList<>();

    String sql = """
        SELECT p.nome, r.pontuacao, r.kills, r.bosses_derrotados
        FROM ranking r
        JOIN player p ON p.id = r.player_id
        ORDER BY r.pontuacao DESC
        LIMIT 10
        """;

    try (Connection conn = Conexao.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            String nome = rs.getString("nome");
            int pontuacao = rs.getInt("pontuacao");
            int kills = rs.getInt("kills");
            int bosses = rs.getInt("bosses_derrotados");

            ranking.add(nome + "|" + pontuacao + "|" + kills + "|" + bosses);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return ranking;
}
}