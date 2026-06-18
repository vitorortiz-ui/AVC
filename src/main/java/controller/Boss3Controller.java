package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import model.Player;
import model.Run;

public class Boss3Controller {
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
    private int bossHpMax = 1000;
    private int bossHp = bossHpMax;
    private int bossDano = 90;
    private boolean venceu = false;

    @FXML
    public void initialize() {
        heroiHp = LojaController.heroiHp;
        heroiHpMax = LojaController.heroiHpMax;
        heroiDano = LojaController.heroiDano;
        heroiSorte = LojaController.heroiSorte;
        atualizarTela();
        labelLog.setText("Tung Tung Tung Sahur emerge das trevas ancestrais...");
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

        int danoBoss = bossDano + (int)(Math.random() * 20);
        heroiHp -= danoBoss;
        if (heroiHp < 0) heroiHp = 0;
        atualizarTela();

        labelLog.setText(labelLog.getText() + "\nTung Tung Tung Sahur causou " + danoBoss + " de dano.");

        if (heroiHp <= 0) {
            morrer();
        }
    }

    private void vencer() {
        venceu = true;
        btnAtacar.setVisible(false);
        btnContinuar.setVisible(true);
        btnContinuar.setText("🏆 Finalizar Jornada");
        labelLog.setText("🏆 VITÓRIA! Você derrotou Tung Tung Tung Sahur e completou a campanha!");
        SkillsController.skillPoints += 10;

        LojaController.heroiHp = heroiHp;
        LojaController.heroiHpMax = heroiHpMax;

        finalizarRun(false, true);
    }

    private void morrer() {
        btnAtacar.setVisible(false);
        btnContinuar.setVisible(true);
        btnContinuar.setText("Voltar ao Acampamento");
        labelLog.setText("💀 Você foi derrotado por Tung Tung Tung Sahur...");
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
        if (venceu) {
            model.Inventario.limpar();
        }
        App.setRoot("Menu");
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