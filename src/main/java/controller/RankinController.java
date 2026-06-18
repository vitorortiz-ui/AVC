package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import java.util.List;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class RankinController {

    @FXML private VBox listaRanking;

    @FXML
    public void initialize() {
        carregarRanking();
    }

    private void carregarRanking() {
        listaRanking.getChildren().clear();

        List<String> top10 = new DAO.RankingDAO().buscarTop10();

        if (top10.isEmpty()) {
            Label vazio = new Label("Nenhum herói entrou no ranking ainda.");
            vazio.setStyle("-fx-text-fill: #888;");
            vazio.setFont(new Font(16.0));
            listaRanking.getChildren().add(vazio);
            return;
        }

        int posicao = 1;
        for (String linha : top10) {
            listaRanking.getChildren().add(criarLinha(posicao, linha));
            posicao++;
        }
    }

  private HBox criarLinha(int posicao, String dados) {
    String[] partes = dados.split("\\|");
    String nome = partes[0];
    String pontuacao = partes[1];
    String kills = partes[2];
    String bosses = partes[3];

    HBox linha = new HBox(20);
    linha.setStyle("-fx-background-color: #2a2a3e; -fx-background-radius: 8; -fx-padding: 12 20 12 20;");
    linha.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

    String medalha = switch (posicao) {
        case 1 -> "🥇";
        case 2 -> "🥈";
        case 3 -> "🥉";
        default -> "#" + posicao;
    };

    Label labelPosicao = new Label(medalha);
    labelPosicao.setStyle("-fx-text-fill: #FFCC66; -fx-font-weight: bold;");
    labelPosicao.setFont(new Font(18.0));
    labelPosicao.setPrefWidth(50);

    VBox infoBox = new VBox(4);

    Label labelNome = new Label(nome + "  —  " + pontuacao + " pts");
    labelNome.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
    labelNome.setFont(new Font(17.0));

    Label labelDetalhe = new Label("☠️ " + kills + " kills   👑 " + bosses + " boss(es) derrotado(s)");
    labelDetalhe.setStyle("-fx-text-fill: #999;");
    labelDetalhe.setFont(new Font(13.0));

    infoBox.getChildren().addAll(labelNome, labelDetalhe);

    linha.getChildren().addAll(labelPosicao, infoBox);
    return linha;
}

    @FXML
    private void exportarCSV() {
        List<String> top10 = new DAO.RankingDAO().buscarTop10();
        util.CSVExporter.exportar(top10);
    }

    @FXML
    private void voltarMenu() throws IOException {
        App.setRoot("Menu");
    }
}