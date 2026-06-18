package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import model.Inventario;
import model.Item;

public class InventarioController {

    @FXML private Label labelArma;
    @FXML private Label labelStatsArma;
    @FXML private Label labelArmadura;
    @FXML private Label labelStatsArmadura;
    @FXML private Label labelCapacete;
    @FXML private Label labelStatsCapacete;
    @FXML private Label labelBota;
    @FXML private Label labelStatsBota;
    @FXML private Label labelTotal;

    @FXML
    public void initialize() {
        preencher(Inventario.arma, labelArma, labelStatsArma);
        preencher(Inventario.armadura, labelArmadura, labelStatsArmadura);
        preencher(Inventario.capacete, labelCapacete, labelStatsCapacete);
        preencher(Inventario.bota, labelBota, labelStatsBota);

        labelTotal.setText("Bônus Total: +" + Inventario.getBonusDano() + " Dano  +"
                + Inventario.getBonusVida() + " Vida  +"
                + Inventario.getBonusSorte() + " Sorte");
    }

    private void preencher(Item item, Label labelNome, Label labelStats) {
        if (item == null) {
            labelNome.setText("Nenhum equipado");
            labelStats.setText("");
        } else {
            labelNome.setText(item.getNome() + " (" + item.getRaridade() + ")");
            labelStats.setText(item.getStatsTexto());
        }
    }

    @FXML
    private void fechar() {
        Stage stage = (Stage) labelArma.getScene().getWindow();
        stage.close();
    }
}