package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import model.Inventario;
import model.Item;

public class LojaEspecialController {

    @FXML private Label labelSubtitulo;
    @FXML private Label labelNome1, labelTipo1, labelStats1, labelRaridade1;
    @FXML private Label labelNome2, labelTipo2, labelStats2, labelRaridade2;
    @FXML private Label labelNome3, labelTipo3, labelStats3, labelRaridade3;
    @FXML private Label labelLog;
    @FXML private Button btnContinuar;

    // Define qual boss foi derrotado (1, 2 ou 3) -- setado antes de entrar nessa tela
    public static int bossAtual = 1;

    private Item[] opcoes = new Item[3];

    @FXML
    public void initialize() {
        gerarDrops();
        preencherCard(0, labelNome1, labelTipo1, labelStats1, labelRaridade1);
        preencherCard(1, labelNome2, labelTipo2, labelStats2, labelRaridade2);
        preencherCard(2, labelNome3, labelTipo3, labelStats3, labelRaridade3);

        String nomeBoss = switch (bossAtual) {
            case 1 -> "Michael Jackson";
            case 2 -> "Mark Invencível";
            case 3 -> "Tung Tung Tung Sahur";
            default -> "Boss";
        };
        labelSubtitulo.setText("Escolha 1 item gratuito dropado por " + nomeBoss);
    }

    private void gerarDrops() {
        if (bossAtual == 1) {
            opcoes[0] = new Item("Lâmina do Rei do Pop", "ARMA", 20, 0, 5, "Lendário");
            opcoes[1] = new Item("Manto Moonwalk", "ARMADURA", 0, 35, 10, "Lendário");
            opcoes[2] = new Item("Luva de Cristal", "CAPACETE", 10, 10, 5, "Lendário");
        } else if (bossAtual == 2) {
            opcoes[0] = new Item("Punho Invencível", "ARMA", 35, 0, 5, "Lendário");
            opcoes[1] = new Item("Armadura Inquebrável", "ARMADURA", 0, 60, 0, "Lendário");
            opcoes[2] = new Item("Botas da Resistência", "BOTA", 5, 20, 10, "Lendário");
        } else {
            opcoes[0] = new Item("Lâmina Sahur", "ARMA", 50, 0, 10, "Mítico");
            opcoes[1] = new Item("Égide Divina", "ARMADURA", 0, 80, 5, "Mítico");
            opcoes[2] = new Item("Coroa Ancestral", "CAPACETE", 15, 30, 15, "Mítico");
        }
    }

    private void preencherCard(int index, Label nome, Label tipo, Label stats, Label raridade) {
        Item item = opcoes[index];
        nome.setText(item.getNome());
        tipo.setText(item.getTipo());
        stats.setText(item.getStatsTexto());
        raridade.setText("✨ " + item.getRaridade());
    }

    @FXML
    private void escolherItem1() { escolher(0); }

    @FXML
    private void escolherItem2() { escolher(1); }

    @FXML
    private void escolherItem3() { escolher(2); }

    private void escolher(int index) {
        Item item = opcoes[index];
        Inventario.equipar(item);

        LojaController.heroiDano += item.getDano();
        LojaController.heroiHpMax += item.getVida();
        LojaController.heroiHp = Math.min(LojaController.heroiHp + item.getVida(), LojaController.heroiHpMax);
        LojaController.heroiSorte += item.getSorte();

        labelLog.setText("Você escolheu: " + item.getNome() + "!");
        btnContinuar.setVisible(true);
    }

    @FXML
    private void continuar() throws IOException {
        if (bossAtual == 1) {
            App.setRoot("Jornada2");
        } else if (bossAtual == 2) {
            App.setRoot("Jornada3");
        } else {
            // Derrotou o boss final -- vitória!
            App.setRoot("Menu");
        }
    }
}