package DAO;

import model.Player;
import java.sql.*;

public class PlayerDAO {

    public Player buscarPorNome(String nome) {
        String sql = "SELECT * FROM player WHERE nome = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapear(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public Player criar(String nome) {
        String sql = "INSERT INTO player(nome) VALUES (?) RETURNING *";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapear(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void atualizarSkills(Player player) {
        String sql = "UPDATE player SET skill_points = ?, meta_vida = ?, " +
                     "meta_dano = ?, meta_sorte = ?, total_kills = ?, total_runs = ? " +
                     "WHERE id = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, player.getSkillPoints());
            stmt.setInt(2, player.getMetaVida());
            stmt.setInt(3, player.getMetaDano());
            stmt.setInt(4, player.getMetaSorte());
            stmt.setInt(5, player.getTotalKills());
            stmt.setInt(6, player.getTotalRuns());
            stmt.setInt(7, player.getId());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Player mapear(ResultSet rs) throws SQLException {
        Player p = new Player();
        p.setId(rs.getInt("id"));
        p.setNome(rs.getString("nome"));
        p.setSkillPoints(rs.getInt("skill_points"));
        p.setMetaVida(rs.getInt("meta_vida"));
        p.setMetaDano(rs.getInt("meta_dano"));
        p.setMetaSorte(rs.getInt("meta_sorte"));
        p.setTotalKills(rs.getInt("total_kills"));
        p.setTotalRuns(rs.getInt("total_runs"));
        return p;
    }
}