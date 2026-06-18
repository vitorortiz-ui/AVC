package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LojaController {

    @FXML private Label labelMoedas;
    @FXML private Label labelLog;
    @FXML private Button btnComprar1;
    @FXML private Button btnComprar2;
    @FXML private Button btnComprar3;
    @FXML private Button btnComprar4;

    // Stats passados da Jornada (estático por enquanto)
    public static int moedas = 0;
    public static int heroiHp = 100;
    public static int heroiHpMax = 100;
    public static int heroiDano = 15;
    public static int heroiSorte = 5;
    public static int kills = 0;
    public static int areaAtual = 1;
    public static int encontroAtual = 1;
    // Preços
    private final int[] precos = {30, 50, 45, 120};
    private final String[] nomes = {
        "Espada Enferrujada", "Capacete Sombrio",
        "Botas do Viajante", "Armadura Real"
    };
    private final String[] falas = {
        "\"Boa escolha, homie! Essa espada tá afiada igual meu flow!\"",
        "\"Esse capacete vai proteger sua cabeça, fo shizzle!\"",
        "\"Essas botas vão te deixar rápido que nem fumaça, ya feel me?\"",
        "\"Armadura real pra um guerreiro real, drop it like it's hot!\""
    };

  @FXML
public void initialize() {
    System.out.println("=== LOJA ABERTA ===");
    System.out.println("Inventario.arma: " + model.Inventario.arma);
    atualizarMoedas();
}

    @FXML
    private void comprarItem1() { comprar(0, 10, 0, 0); }

    @FXML
    private void comprarItem2() { comprar(1, 0, 15, 2); }

    @FXML
    private void comprarItem3() { comprar(2, 0, 5, 5); }

    @FXML
    private void comprarItem4() { comprar(3, 0, 40, 0); }

   private void comprar(int index, int dano, int vida, int sorte) {
    System.out.println("=== COMPRANDO ITEM " + index + " ===");
    System.out.println("Inventario.arma ANTES: " + model.Inventario.arma);
       if (moedas < precos[index]) {
        labelLog.setText("❌ Moedas insuficientes para " + nomes[index] + "!");
        labelLog.setStyle("-fx-text-fill: #ff4444; -fx-font-size: 16px;");
        return;
    }
    moedas -= precos[index];

    String[] tipos = {"ARMA", "CAPACETE", "BOTA", "ARMADURA"};
    String[] raridades = {"Comum", "Raro", "Raro", "Épico"};
    model.Item item = new model.Item(nomes[index], tipos[index], dano, vida, sorte, raridades[index]);
    model.Inventario.equipar(item);

    heroiDano += dano;
    heroiHpMax += vida;
    heroiHp = Math.min(heroiHp + vida, heroiHpMax);
    heroiSorte += sorte;

    atualizarMoedas();
    labelLog.setText(falas[index]);
    labelLog.setStyle("-fx-text-fill: #66ff66; -fx-font-size: 15px;");

    switch (index) {
        case 0 -> btnComprar1.setDisable(true);
        case 1 -> btnComprar2.setDisable(true);
        case 2 -> btnComprar3.setDisable(true);
        case 3 -> btnComprar4.setDisable(true);
    }
}

    @FXML
private void continuarParaBoss() throws IOException {
    if (LojaController.areaAtual == 1) {
        App.setRoot("Boss");
    } else if (LojaController.areaAtual == 2) {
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