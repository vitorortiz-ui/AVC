package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

    // ── IMAGENS ──────────────────────────────────────────────────────────────
    @FXML private ImageView imgBoss;
    @FXML private ImageView imgHeroi;
    @FXML private ImageView imgBackground;
    // ─────────────────────────────────────────────────────────────────────────

    private int heroiHp;
    private int heroiHpMax;
    private int heroiDano;
    private int heroiSorte;
    private int bossHpMax = 1000;
    private int bossHp    = bossHpMax;
    private int bossDano  = 90;
    private boolean venceu = false;

    @FXML
    public void initialize() {
        heroiHp    = LojaController.heroiHp;
        heroiHpMax = LojaController.heroiHpMax;
        heroiDano  = LojaController.heroiDano;
        heroiSorte = LojaController.heroiSorte;

        carregarImagens();
        atualizarTela();
        labelLog.setText("Tung Tung Tung Sahur emerge das trevas ancestrais...");
    }

    // ── CARREGA IMAGENS ───────────────────────────────────────────────────────
    private void carregarImagens() {
        imgBoss.setImage(carregarImagem("/imagens/TTT.png"));
        imgBoss.setFitHeight(320); // boss final maior que todos
        imgBoss.setPreserveRatio(true);

        imgHeroi.setImage(carregarImagem("/imagens/Guerreiro.png"));
        imgHeroi.setFitHeight(200);
        imgHeroi.setPreserveRatio(true);

        imgBackground.setImage(carregarImagem("/imagens/jornada3.png"));
    }

    private Image carregarImagem(String caminho) {
        var stream = getClass().getResourceAsStream(caminho);
        if (stream == null) {
            System.err.println("IMAGEM NÃO ENCONTRADA: " + caminho);
            return null;
        }
        return new Image(stream);
    }
    // ─────────────────────────────────────────────────────────────────────────

    @FXML
    private void atacarBoss() {
        int danoHeroi     = heroiDano + (int)(Math.random() * 8);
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
        LojaController.bossesDerrotados++;
        venceu = true;
        btnAtacar.setVisible(false);
        btnContinuar.setVisible(true);
        btnContinuar.setText("🏆 Finalizar Jornada");
        labelLog.setText("🏆 VITÓRIA! Você derrotou Tung Tung Tung Sahur e completou a campanha!");
        SkillsController.skillPoints += 10;

        LojaController.heroiHp    = heroiHp;
        LojaController.heroiHpMax = heroiHpMax;

        finalizarRun(false, true);
    }

    private void morrer() {
        finalizarRun(true, false);
        model.Inventario.limpar();
        btnAtacar.setVisible(false);
        btnVoltar.setVisible(false);
        btnContinuar.setVisible(true);
        btnContinuar.setText("💀 Voltar ao Acampamento");
        labelLog.setText("💀 Você foi derrotado por Tung Tung Tung Sahur...");
    }

    private void finalizarRun(boolean morreu, boolean bossDerrotado) {
        Player player = LoginController.playerAtual;
        if (player == null) return;

        int kills     = LojaController.kills;
        int moedas    = LojaController.moedas;
        int pontuacao = kills + moedas + LojaController.bossesDerrotados;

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
        new DAO.RankingDAO().salvar(player.getId(), pontuacao, kills, LojaController.bossesDerrotados);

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