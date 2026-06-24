package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Jornada2Controller {

    @FXML private Label labelArea;
    @FXML private Label labelEncontro;
    @FXML private Label labelMoedas;
    @FXML private Label labelNomeInimigo;
    @FXML private Label labelHpInimigo;
    @FXML private ProgressBar hpBarInimigo;
    @FXML private Label labelNomeHeroi;
    @FXML private Label labelHpHeroi;
    @FXML private ProgressBar hpBarHeroi;
    @FXML private Label labelLog;
    @FXML private Label labelDano;
    @FXML private Label labelVida;
    @FXML private Label labelSorte;
    @FXML private Label labelSkillPoints;
    @FXML private Button btnAtacar;
    @FXML private Button btnFugir;
    @FXML private Button btnContinuar;

    // ── IMAGENS ──────────────────────────────────────────────────────────────
    @FXML private ImageView imgInimigo;
    @FXML private ImageView imgHeroi;
    @FXML private ImageView imgBackground;

    private Image[] imagensInimigos;
    // ─────────────────────────────────────────────────────────────────────────

    // Carrega stats vindos da Loja/LojaEspecial (continuidade da run)
    private int heroiHpMax = LojaController.heroiHpMax;
    private int heroiHp    = LojaController.heroiHp;
    private int heroiDano  = LojaController.heroiDano;
    private int heroiSorte = LojaController.heroiSorte;
    private int moedas     = LojaController.moedas;
    private int skillPoints = SkillsController.skillPoints;
    private int kills      = LojaController.kills;

    private int encontroAtual  = 1;
    private int totalEncontros = 5;
    private int areaAtual      = 2;

    private String[] nomesInimigos  = {"Cavaleiro Corrompido", "Arqueiro Amaldiçoado", "Golem de Pedra", "Fantasma Real"};
    private int[]    vidaInimigos   = {120, 90, 150, 100};
    private int[]    danoInimigos   = {25, 30, 20, 28};
    private int[]    moedasInimigos = {20, 22, 25, 24};

    private int inimigoIndex;
    private int inimigoHpMax;
    private int inimigoHp;
    private int inimigoDano;
    private int inimigoMoedas;

    @FXML
    public void initialize() {
        carregarImagens();
        atualizarStats();
        novoInimigo();
    }

    // ── CARREGA TODAS AS IMAGENS UMA ÚNICA VEZ ───────────────────────────────
  private void carregarImagens() {
    imagensInimigos = new Image[]{
        carregarImagem("/imagens/Knight.png"),
        carregarImagem("/imagens/Arqueiro.png"),
        carregarImagem("/imagens/golem.png"),
        carregarImagem("/imagens/fantasma.png"),
        carregarImagem("/imagens/Guerreiro.png")
    };

    imgHeroi.setImage(carregarImagem("/imagens/Guerreiro.png"));
    imgBackground.setImage(carregarImagem("/imagens/jornada2.png"));

    // Tamanhos individuais por personagem
imgHeroi.setFitHeight(200);
imgHeroi.setPreserveRatio(true);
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

    private void novoInimigo() {
        inimigoIndex  = (int) (Math.random() * nomesInimigos.length);
        inimigoHpMax  = vidaInimigos[inimigoIndex];
        inimigoHp     = inimigoHpMax;
        inimigoDano   = danoInimigos[inimigoIndex];
        inimigoMoedas = moedasInimigos[inimigoIndex];

        labelNomeInimigo.setText(nomesInimigos[inimigoIndex]);
        labelEncontro.setText("Encontro " + encontroAtual + " / " + totalEncontros);
        atualizarHpInimigo();
        atualizarHpHeroi();

        imgInimigo.setImage(imagensInimigos[inimigoIndex]); // ← troca a imagem do inimigo
imgInimigo.setFitHeight(200);
imgInimigo.setPreserveRatio(true);

        btnAtacar.setVisible(true);
        btnFugir.setVisible(true);
        btnContinuar.setVisible(false);

        labelLog.setText("Um " + nomesInimigos[inimigoIndex] + " aparece!");
    }

    @FXML
    private void atacar() {
        int danoHeroi    = heroiDano + (int)(Math.random() * 5);
        int chanceCritico = 10 + heroiSorte;
        boolean critico  = (int)(Math.random() * 100) < chanceCritico;
        if (critico) danoHeroi *= 2;

        inimigoHp -= danoHeroi;
        if (inimigoHp < 0) inimigoHp = 0;
        atualizarHpInimigo();

        if (inimigoHp <= 0) {
            int ouroBonus = (int)(inimigoMoedas * heroiSorte * 0.05);
            int ouroTotal = inimigoMoedas + ouroBonus;
            moedas      += ouroTotal;
            skillPoints += 1;
            kills       += 1;
            SkillsController.skillPoints += 1;

            model.Player player = LoginController.playerAtual;
            if (player != null) {
                player.setSkillPoints(SkillsController.skillPoints);
                player.setTotalKills(player.getTotalKills() + 1);
                new DAO.PlayerDAO().atualizarSkills(player);
            }

            labelLog.setText((critico ? "🔥 CRÍTICO! " : "") +
                    "Você derrotou o " + nomesInimigos[inimigoIndex] +
                    "! +" + ouroTotal + " moedas" +
                    (ouroBonus > 0 ? " (+" + ouroBonus + " bônus sorte)" : "") + ".");

            atualizarStats();
            btnAtacar.setVisible(false);
            btnFugir.setVisible(false);
            btnContinuar.setVisible(true);
            return;
        }

        // Inimigo contra-ataca
        int danoInimigo = inimigoDano + (int)(Math.random() * 5);
        heroiHp -= danoInimigo;
        if (heroiHp < 0) heroiHp = 0;
        atualizarHpHeroi();

        labelLog.setText((critico ? "🔥 CRÍTICO! " : "") +
                "Você causou " + danoHeroi + " de dano. " +
                nomesInimigos[inimigoIndex] + " causou " + danoInimigo + " de dano.");

        if (heroiHp <= 0) {
            morrer();
        }
    }

    @FXML
    private void continuar() {
        encontroAtual++;

        if (encontroAtual > totalEncontros) {
            LojaController.moedas       = moedas;
            LojaController.heroiHp      = heroiHp;
            LojaController.heroiHpMax   = heroiHpMax;
            LojaController.heroiDano    = heroiDano;
            LojaController.heroiSorte   = heroiSorte;
            LojaController.kills        = kills;
            LojaController.areaAtual    = areaAtual;
            LojaController.encontroAtual = encontroAtual;

            try {
                App.setRoot("Loja");
            } catch (IOException e) {
                e.printStackTrace();
            }
            return;
        }

        novoInimigo();
    }

    @FXML
    private void fugir() throws IOException {
        finalizarRunFuga();
        App.setRoot("Menu");
    }

    @FXML
    private void voltarMenu() throws IOException {
        App.setRoot("Menu");
    }

    @FXML
    private void abrirInventario() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                getClass().getResource("/com/mycompany/avc/Inventario.fxml")
            );
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage stage = new javafx.stage.Stage();
            stage.setTitle("Inventário");
            stage.setScene(new javafx.scene.Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void morrer() {
        finalizarRun(true, false);
        model.Inventario.limpar();

        btnAtacar.setVisible(false);
        btnFugir.setVisible(false);
        btnContinuar.setVisible(false);

        labelLog.setText("Você morreu... Voltando ao acampamento.");

        try {
            App.setRoot("Menu");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void finalizarRunFuga() {
        finalizarRun(false, false);
    }

    private void finalizarRun(boolean morreu, boolean bossDerrotado) {
        model.Player player = LoginController.playerAtual;
        if (player == null) return;

        int pontuacao = kills + moedas + (bossDerrotado ? 1 : 0);

        model.Run run = new model.Run();
        run.setPlayerId(player.getId());
        run.setAreaAtual(areaAtual);
        run.setEncontros(encontroAtual);
        run.setKills(kills);
        run.setMoedas(moedas);
        run.setBossDerrotado(bossDerrotado);
        run.setMorreu(morreu);
        run.setPontuacao(pontuacao);

        new DAO.RunDAO().salvar(run);
        new DAO.RankingDAO().salvar(player.getId(), pontuacao, kills, bossDerrotado ? 1 : 0);

        player.setTotalRuns(player.getTotalRuns() + 1);
        new DAO.PlayerDAO().atualizarSkills(player);
    }

    private void atualizarHpInimigo() {
        hpBarInimigo.setProgress((double) inimigoHp / inimigoHpMax);
        labelHpInimigo.setText("HP: " + inimigoHp + " / " + inimigoHpMax);
    }

    private void atualizarHpHeroi() {
        hpBarHeroi.setProgress((double) heroiHp / heroiHpMax);
        labelHpHeroi.setText("HP: " + heroiHp + " / " + heroiHpMax);
    }

    private void atualizarStats() {
        labelDano.setText("⚔️ Dano: " + heroiDano);
        labelVida.setText("❤️ Vida: " + heroiHpMax);
        labelSorte.setText("🍀 Sorte: " + heroiSorte);
        labelSkillPoints.setText("✨ SP: " + skillPoints);
        labelMoedas.setText("💰 " + moedas + " moedas");
    }
}