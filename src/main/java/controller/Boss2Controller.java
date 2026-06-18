package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import model.Player;
import model.Run;

public class Boss2Controller {
    @FXML private Label labelNomeBoss;
    @FXML private Label labelHpBoss;
    @FXML private ProgressBar hpBarBoss;
    @FXML private Label labelHpHeroi;
    @FXML private ProgressBar hpBarHeroi;
    @FXML private Label labelLog;
    @FXML private Button btnAtacar;
    @FXML private Button btnVoltar;
    @FXML private Button btnContinuar;

    private int heroiHp;
    private int heroiHpMax;
    private int heroiDano;
    private int heroiSorte;
    private int bossHpMax = 600;
    private int bossHp = bossHpMax;
    private int bossDano = 60;

    @FXML
    public void initialize() {
        heroiHp = LojaController.heroiHp;
        heroiHpMax = LojaController.heroiHpMax;
        heroiDano = LojaController.heroiDano;
        heroiSorte = LojaController.heroiSorte;
        atualizarTela();
        labelLog.setText("Mark Invencível flexiona os músculos diante de você...");
    }

    @FXML
    private void atacarBoss() {
        int danoHeroi = heroiDano + (int)(Math.random() * 8);
        int chanceCritico = 10 + heroiSorte;
        if ((int)(Math.random() * 100) < chanceCritico) {
            danoHeroi *= 2;
            labelLog.setText("🔥 CRÍTICO! Você causou " + danoHeroi + " de dano!");
        } else {
            labelLog.setText("Você causou " + danoHeroi + " de dano no boss.");
        }
        bossHp -= danoHeroi;
        if (bossHp < 0) bossHp = 0;
        atualizarTela();

        if (bossHp <= 0) {
            vencer();
            return;
        }

        int danoBoss = bossDano + (int)(Math.random() * 15);
        heroiHp -= danoBoss;
        if (heroiHp < 0) heroiHp = 0;
        atualizarTela();

        labelLog.setText(labelLog.getText() + "\nMark Invencível causou " + danoBoss + " de dano.");

        if (heroiHp <= 0) {
            morrer();
        }
    }

    private void vencer() {
        btnAtacar.setVisible(false);
        btnContinuar.setVisible(true);
        labelLog.setText("🏆 Você derrotou Mark Invencível!");
        SkillsController.skillPoints += 5;

        LojaController.heroiHp = heroiHp;
        LojaController.heroiHpMax = heroiHpMax;
        LojaController.heroiDano = heroiDano;
        LojaController.heroiSorte = heroiSorte;

        finalizarRun(false, true);
    }

    private void morrer() {
        btnAtacar.setVisible(false);
        btnContinuar.setVisible(true);
        btnContinuar.setText("Voltar ao Acampamento");
        labelLog.setText("💀 Você foi derrotado por Mark Invencível...");
        finalizarRun(true, false);
        model.Inventario.limpar();
    }

    private void finalizarRun(boolean morreu, boolean bossDerrotado) {
        Player player = LoginController.playerAtual;
        if (player == null) return;

        int kills = LojaController.kills;
        int moedas = LojaController.moedas;
        int pontuacao = kills + moedas + (bossDerrotado ? 1 : 0);

        Run run = new Run();
        run.setPlayerId(player.getId());
        run.setAreaAtual(LojaController.areaAtual);
        run.setEncontros(LojaController.encontroAtual);
        run.setKills(kills);
        run.setMoedas(moedas);
        run.setBossDerrotado(bossDerrotado);
        run.setMorreu(morreu);
        run.setPontuacao(pontuacao);

        new DAO.RunDAO().salvar(run);
        new DAO.RankingDAO().salvar(player.getId(), pontuacao, kills, bossDerrotado ? 1 : 0);

        player.setTotalRuns(player.getTotalRuns() + 1);
        player.setSkillPoints(SkillsController.skillPoints);
        new DAO.PlayerDAO().atualizarSkills(player);
    }

    @FXML
    private void continuar() throws IOException {
        if (btnContinuar.getText().equals("Voltar ao Acampamento")) {
            App.setRoot("Menu");
            return;
        }
        LojaEspecialController.bossAtual = 2;
        App.setRoot("LojaEspecial");
    }

    @FXML
    private void voltarMenu() throws IOException {
        App.setRoot("Menu");
    }

    private void atualizarTela() {
        labelHpBoss.setText("HP: " + bossHp + " / " + bossHpMax);
        hpBarBoss.setProgress((double) bossHp / bossHpMax);
        labelHpHeroi.setText("Seu HP: " + heroiHp + " / " + heroiHpMax);
        hpBarHeroi.setProgress((double) heroiHp / heroiHpMax);
    }
}