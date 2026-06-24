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

    // ── IMAGENS ──────────────────────────────────────────────────────────────
    @FXML private ImageView imgBoss;
    @FXML private ImageView imgHeroi;
    @FXML private ImageView imgBackground;
    // ─────────────────────────────────────────────────────────────────────────

    private int heroiHp;
    private int heroiHpMax;
    private int heroiDano;
    private int heroiSorte;
    private int bossHpMax = 600;
    private int bossHp    = bossHpMax;
    private int bossDano  = 60;

    @FXML
    public void initialize() {
        heroiHp    = LojaController.heroiHp;
        heroiHpMax = LojaController.heroiHpMax;
        heroiDano  = LojaController.heroiDano;
        heroiSorte = LojaController.heroiSorte;

        carregarImagens();
        atualizarTela();
        labelLog.setText("Mark Invencível flexiona os músculos diante de você...");
    }

    // ── CARREGA IMAGENS ───────────────────────────────────────────────────────
    private void carregarImagens() {
        imgBoss.setImage(carregarImagem("/imagens/Mark.png"));
        imgBoss.setFitHeight(280);
        imgBoss.setPreserveRatio(true);

        imgHeroi.setImage(carregarImagem("/imagens/Guerreiro.png"));
        imgHeroi.setFitHeight(200);
        imgHeroi.setPreserveRatio(true);

        imgBackground.setImage(carregarImagem("/imagens/jornada2.png"));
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
        LojaController.bossesDerrotados++;
        btnAtacar.setVisible(false);
        btnContinuar.setVisible(true);
        labelLog.setText("🏆 Você derrotou Mark Invencível!");
        SkillsController.skillPoints += 8;
        LojaController.heroiHp     = heroiHp;
        LojaController.heroiHpMax  = heroiHpMax;
        LojaController.heroiDano   = heroiDano;
        LojaController.heroiSorte  = heroiSorte;
    }

    private void morrer() {
        finalizarRun(true, false);
        model.Inventario.limpar();
        btnAtacar.setVisible(false);
        btnVoltar.setVisible(false);
        btnContinuar.setVisible(true);
        btnContinuar.setText("💀 Voltar ao Acampamento");
        labelLog.setText("💀 Você foi derrotado por Mark Invencível...");
    }

    private void finalizarRun(boolean morreu, boolean bossDerrotado) {
        Player player = LoginController.playerAtual;
        System.out.println("=== FINALIZANDO RUN BOSS2 ===");
        System.out.println("Player: " + (player == null ? "NULL" : player.getNome()));
        System.out.println("kills: " + LojaController.kills);
        System.out.println("moedas: " + LojaController.moedas);
        System.out.println("areaAtual: " + LojaController.areaAtual);
        if (player == null) return;

        int kills    = LojaController.kills;
        int moedas   = LojaController.moedas;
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

        System.out.println("bossDerrotado param: " + bossDerrotado);
        System.out.println("valor enviado para ranking: " + (bossDerrotado ? 1 : 0));

        new DAO.RunDAO().salvar(run);
        new DAO.RankingDAO().salvar(player.getId(), pontuacao, kills, LojaController.bossesDerrotados);

        player.setTotalRuns(player.getTotalRuns() + 1);
        player.setSkillPoints(SkillsController.skillPoints);
        new DAO.PlayerDAO().atualizarSkills(player);
    }

    @FXML
    private void continuar() throws IOException {
        if (btnContinuar.getText().equals("Voltar ao Acampamento") ||
            btnContinuar.getText().equals("💀 Voltar ao Acampamento")) {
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