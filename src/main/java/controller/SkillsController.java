package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class SkillsController {

    @FXML private Label labelSkillPoints;
    @FXML private Label labelNivelVida;
    @FXML private Label labelBonusVida;
    @FXML private Label labelNivelDano;
    @FXML private Label labelBonusDano;
    @FXML private Label labelNivelSorte;
    @FXML private Label labelBonusSorte;
    @FXML private Label labelLog;
    @FXML private Button btnUpVida;
    @FXML private Button btnUpDano;
    @FXML private Button btnUpSorte;

    // Stats permanentes entre runs (estático)
    public static int skillPoints = 0;
    public static int nivelVida = 0;
    public static int nivelDano = 0;
    public static int nivelSorte = 0;

    public static int getBonusVida()  { return nivelVida * 10; }
    public static int getBonusDano()  { return nivelDano * 5; }
    public static int getBonusSorte() { return nivelSorte * 3; }

    @FXML
    public void initialize() {
        atualizar();
    }

    @FXML
    private void upgradeVida() {
        if (skillPoints < 1) {
            labelLog.setText("❌ Skill Points insuficientes!");
            labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
            return;
        }
        skillPoints--;
        nivelVida++;
        labelLog.setText("❤️ Vida melhorada! +" + getBonusVida() + " HP total.");
        labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 16px;");
        atualizar();
    }

    @FXML
    private void upgradeDano() {
        if (skillPoints < 1) {
            labelLog.setText("❌ Skill Points insuficientes!");
            labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
            return;
        }
        skillPoints--;
        nivelDano++;
        labelLog.setText("⚔️ Dano melhorado! +" + getBonusDano() + " Dano total.");
        labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 16px;");
        atualizar();
    }

    @FXML
    private void upgradeSorte() {
        if (skillPoints < 1) {
            labelLog.setText("❌ Skill Points insuficientes!");
            labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
            return;
        }
        skillPoints--;
        nivelSorte++;
        labelLog.setText("🍀 Sorte melhorada! +" + getBonusSorte() + " Sorte total.");
        labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 16px;");
        atualizar();
    }

    @FXML
    private void switchToMenu() throws IOException {
        App.setRoot("Menu");
    }

    private void atualizar() {
        labelSkillPoints.setText("✨ Skill Points: " + skillPoints);
        labelNivelVida.setText("Nível: " + nivelVida);
        labelBonusVida.setText("+" + getBonusVida() + " HP");
        labelNivelDano.setText("Nível: " + nivelDano);
        labelBonusDano.setText("+" + getBonusDano() + " Dano");
        labelNivelSorte.setText("Nível: " + nivelSorte);
        labelBonusSorte.setText("+" + getBonusSorte() + " Sorte");

        btnUpVida.setDisable(skillPoints < 1);
        btnUpDano.setDisable(skillPoints < 1);
        btnUpSorte.setDisable(skillPoints < 1);
    }
}