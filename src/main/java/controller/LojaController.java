package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LojaController {

    @FXML private Label labelMoedas;
    @FXML private Label labelLog;
    @FXML private Label labelNomeItem1, labelTipoItem1, labelStatsItem1, labelRaridadeItem1, labelPrecoItem1;
    @FXML private Label labelNomeItem2, labelTipoItem2, labelStatsItem2, labelRaridadeItem2, labelPrecoItem2;
    @FXML private Label labelNomeItem3, labelTipoItem3, labelStatsItem3, labelRaridadeItem3, labelPrecoItem3;
    @FXML private Label labelNomeItem4, labelTipoItem4, labelStatsItem4, labelRaridadeItem4, labelPrecoItem4;
    @FXML private Button btnComprar1;
    @FXML private Button btnComprar2; 
    @FXML private Button btnComprar3;
    @FXML private Button btnComprar4;
 
    public static int moedas = 0;
    public static int heroiHp = 100;
    public static int heroiHpMax = 100;
    public static int heroiDano = 15;
    public static int heroiSorte = 5;
    public static int kills = 0;
    public static int areaAtual = 1;
    public static int encontroAtual = 1;
    public static int bossesDerrotados = 0;

    // Tipos fixos por slot
    private static final String[] tipos = {"ARMA", "CAPACETE", "BOTA", "ARMADURA"};

    // Itens por área
    private static final String[][] nomesPorArea = {
        {"Espada Enferrujada", "Capacete Sombrio", "Botas do Viajante", "Armadura de Couro"},
        {"Espada de Ferro", "Elmo de Guerra", "Botas Reforçadas", "Armadura de Malha"},
        {"Espada Élfica", "Capacete Sagrado", "Botas do Vento", "Armadura Real"}
    };

    private static final int[][] danosPorArea = {
        {10, 0, 0, 0},
        {20, 0, 0, 0},
        {35, 0, 0, 0}
    };

    private static final int[][] vidaPorArea = {
        {0, 15, 5, 20},
        {0, 25, 10, 40},
        {0, 40, 15, 70}
    };

    private static final int[][] sortePorArea = {
        {0, 2, 5, 0},
        {0, 4, 8, 0},
        {0, 8, 15, 0}
    };

    private static final int[][] precosPorArea = {
        {30, 50, 45, 80},
        {70, 100, 90, 150},
        {130, 180, 160, 250}
    };

    private static final String[][] raridadesPorArea = {
        {"Comum", "Raro", "Raro", "Raro"},
        {"Raro", "Épico", "Épico", "Épico"},
        {"Épico", "Lendário", "Lendário", "Lendário"}
    };

    @FXML
    public void initialize() {
        System.out.println("=== LOJA ABERTA ===");
        System.out.println("Inventario.arma: " + model.Inventario.arma);

        int areaIndex = Math.max(0, Math.min(areaAtual - 1, 2));

        atualizarCard(labelNomeItem1, labelTipoItem1, labelStatsItem1, labelRaridadeItem1, labelPrecoItem1, 0, areaIndex);
        atualizarCard(labelNomeItem2, labelTipoItem2, labelStatsItem2, labelRaridadeItem2, labelPrecoItem2, 1, areaIndex);
        atualizarCard(labelNomeItem3, labelTipoItem3, labelStatsItem3, labelRaridadeItem3, labelPrecoItem3, 2, areaIndex);
        atualizarCard(labelNomeItem4, labelTipoItem4, labelStatsItem4, labelRaridadeItem4, labelPrecoItem4, 3, areaIndex);

        atualizarMoedas();
    }

    private void atualizarCard(Label nome, Label tipo, Label stats, Label raridade, Label preco, int itemIndex, int areaIndex) {
        nome.setText(nomesPorArea[areaIndex][itemIndex]);
        tipo.setText(tipos[itemIndex]);

        StringBuilder sb = new StringBuilder();
        if (danosPorArea[areaIndex][itemIndex] > 0) sb.append("⚔️ +").append(danosPorArea[areaIndex][itemIndex]).append(" Dano  ");
        if (vidaPorArea[areaIndex][itemIndex] > 0) sb.append("❤️ +").append(vidaPorArea[areaIndex][itemIndex]).append(" Vida  ");
        if (sortePorArea[areaIndex][itemIndex] > 0) sb.append("🍀 +").append(sortePorArea[areaIndex][itemIndex]).append(" Sorte");
        stats.setText(sb.toString().trim());

        raridade.setText(raridadesPorArea[areaIndex][itemIndex]);
        preco.setText("💰 " + precosPorArea[areaIndex][itemIndex] + " moedas");
    }

    @FXML
    private void comprarItem1() { comprar(0); }
    @FXML
    private void comprarItem2() { comprar(1); }
    @FXML
    private void comprarItem3() { comprar(2); }
    @FXML
    private void comprarItem4() { comprar(3); }

    private void comprar(int index) {
        int areaIndex = Math.max(0, Math.min(areaAtual - 1, 2));
        int preco = precosPorArea[areaIndex][index];

        System.out.println("=== COMPRANDO ITEM " + index + " ===");
        System.out.println("Inventario.arma ANTES: " + model.Inventario.arma);

        if (moedas < preco) {
            labelLog.setText("❌ Moedas insuficientes para " + nomesPorArea[areaIndex][index] + "!");
            labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
            return;
        }

        moedas -= preco;

        int dano = danosPorArea[areaIndex][index];
        int vida = vidaPorArea[areaIndex][index];
        int sorte = sortePorArea[areaIndex][index];

        model.Item item = new model.Item(
            nomesPorArea[areaIndex][index],
            tipos[index],
            dano, vida, sorte,
            raridadesPorArea[areaIndex][index]
        );
        model.Inventario.equipar(item);

        heroiDano += dano;
        heroiHpMax += vida;
        heroiHp = Math.min(heroiHp + vida, heroiHpMax);
        heroiSorte += sorte;

        atualizarMoedas();
        labelLog.setText(getFalaSnoop(index, areaIndex));
        labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 15px;");

        switch (index) {
            case 0 -> btnComprar1.setDisable(true);
            case 1 -> btnComprar2.setDisable(true);
            case 2 -> btnComprar3.setDisable(true);
            case 3 -> btnComprar4.setDisable(true);
        }
    }

    private String getFalaSnoop(int index, int areaIndex) {
        String[][] falas = {
            {
                "Boa escolha, homie! Essa espada tá afiada igual meu flow!",
                "Esse capacete vai proteger sua cabeça, fo shizzle!",
                "Essas botas vão te deixar rápido que nem fumaça, ya feel me?",
                "Armadura de couro pra começar com o pé direito, drop it!"
            },
            {
                "Espada de ferro tá pesada igual meu álbum, homie!",
                "Elmo de guerra pra um guerreiro sério, fo shizzle!",
                "Botas reforçadas pra aguentar o tranco, ya feel me?",
                "Armadura de malha, proteção de verdade, drop it like it's hot!"
            },
            {
                "Espada élfica? Você tá jogando no nível difícil, homie!",
                "Capacete sagrado pra um herói lendário, fo shizzle!",
                "Botas do vento, você vai voar, ya feel me?",
                "Armadura Real do verdadeiro campeão, drop it like it's hot!"
            }
        };
        return "\"" + falas[areaIndex][index] + "\"";
    }

    @FXML
    private void continuarParaBoss() throws IOException {
        if (areaAtual == 1) {
            App.setRoot("Boss");
        } else if (areaAtual == 2) {
            App.setRoot("Boss2");
        } else {
            App.setRoot("Boss3");
        }
    }

    @FXML
    private void voltarMenu() throws IOException {
        App.setRoot("Menu");
    }

    private void atualizarMoedas() {
        labelMoedas.setText("💰 " + moedas + " moedas");
    }
}