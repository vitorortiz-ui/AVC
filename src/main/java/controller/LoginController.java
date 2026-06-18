package controller;

import DAO.PlayerDAO;
import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Player;

public class LoginController {

    @FXML private TextField campoNome;
    @FXML private Label labelErro;

    // Player atual da sessão, acessível em todo o jogo
    public static Player playerAtual;

    @FXML
    private void entrar() throws IOException {
        String nome = campoNome.getText().trim();

        if (nome.isEmpty()) {
            labelErro.setText("Digite um nome para continuar!");
            return;
        }

        PlayerDAO dao = new PlayerDAO();
        Player player = dao.buscarPorNome(nome);

        if (player == null) {
            player = dao.criar(nome);
        }

        if (player == null) {
            labelErro.setText("Erro ao conectar com o banco de dados.");
            return;
        }

        playerAtual = player;

        // Carrega os upgrades salvos do banco para o SkillsController
        SkillsController.skillPoints = player.getSkillPoints();
        SkillsController.nivelVida = player.getMetaVida();
        SkillsController.nivelDano = player.getMetaDano();
        SkillsController.nivelSorte = player.getMetaSorte();

        App.setRoot("Menu");
    }
}