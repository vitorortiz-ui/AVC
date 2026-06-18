package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import DAO.PlayerDAO;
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
private int getCustoProximoNivel(int nivelAtual) {
    return (nivelAtual + 1) * 2;
} 
    @FXML
    public void initialize() {
        atualizar();
    }

    @FXML

private void upgradeVida() {
    int custo = getCustoProximoNivel(nivelVida);
    if (skillPoints < custo) {
        labelLog.setText("❌ Você precisa de " + custo + " Skill Points para o próximo nível!");
        labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
        return; 
    }
    skillPoints -= custo;
    nivelVida++;
    labelLog.setText("❤️ Vida melhorada! +" + getBonusVida() + " HP total.");
    labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 16px;");
    atualizar();
    salvarProgresso();
}

@FXML
private void upgradeDano() {
    int custo = getCustoProximoNivel(nivelDano);
    if (skillPoints < custo) {
        labelLog.setText("❌ Você precisa de " + custo + " Skill Points para o próximo nível!");
        labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
        return;
    }
    skillPoints -= custo;
    nivelDano++;
    labelLog.setText("⚔️ Dano melhorado! +" + getBonusDano() + " Dano total.");
    labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 16px;");
    atualizar();
    salvarProgresso();
}

@FXML
private void upgradeSorte() {
    int custo = getCustoProximoNivel(nivelSorte);
    if (skillPoints < custo) {
        labelLog.setText("❌ Você precisa de " + custo + " Skill Points para o próximo nível!");
        labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
        return;
    }
    skillPoints -= custo;
    nivelSorte++;
    labelLog.setText("🍀 Sorte melhorada! +" + getBonusSorte() + " Sorte total.");
    labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 16px;");
    atualizar();
    salvarProgresso();
}
 
    @FXML
    private void salvarProgresso() {
    model.Player player = LoginController.playerAtual;
    if (player == null) return;

    player.setSkillPoints(skillPoints);
    player.setMetaVida(nivelVida);
    player.setMetaDano(nivelDano);
    player.setMetaSorte(nivelSorte);

    new PlayerDAO().atualizarSkills(player);
}
    @FXML
    private void switchToMenu() throws IOException {
        App.setRoot("Menu");
    }

    private void atualizar() {
    labelSkillPoints.setText("✨ Skill Points: " + skillPoints);

    int custoVida = getCustoProximoNivel(nivelVida);
    int custoDano = getCustoProximoNivel(nivelDano);
    int custoSorte = getCustoProximoNivel(nivelSorte);

    labelNivelVida.setText("Nível: " + nivelVida);
    labelBonusVida.setText("+" + getBonusVida() + " HP");

    labelNivelDano.setText("Nível: " + nivelDano);
    labelBonusDano.setText("+" + getBonusDano() + " Dano");

    labelNivelSorte.setText("Nível: " + nivelSorte);
    labelBonusSorte.setText("+" + getBonusSorte() + " Sorte");

    btnUpVida.setText("⬆ Melhorar (Custo: " + custoVida + " SP)");
    btnUpDano.setText("⬆ Melhorar (Custo: " + custoDano + " SP)");
    btnUpSorte.setText("⬆ Melhorar (Custo: " + custoSorte + " SP)");

    btnUpVida.setDisable(skillPoints < custoVida);
    btnUpDano.setDisable(skillPoints < custoDano);
    btnUpSorte.setDisable(skillPoints < custoSorte);
}
}