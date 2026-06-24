package controller;
 
import com.mycompany.avc.App;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.event.ActionEvent;
import java.io.File;
import java.io.IOException;
 import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
public class MenuController { 
 
  @FXML
private void switchToJornada() throws IOException {
    model.Inventario.limpar();
    LojaController.moedas = 0;
    LojaController.heroiHp = 100 + SkillsController.getBonusVida();
    LojaController.heroiHpMax = 100 + SkillsController.getBonusVida();
    LojaController.heroiDano = 15 + SkillsController.getBonusDano();
    LojaController.heroiSorte = 5 + SkillsController.getBonusSorte();
    LojaController.bossesDerrotados = 0;
    App.setRoot("Jornada");
}
@FXML
private void switchToSkills() throws IOException {
    App.setRoot("Skills");
}

@FXML
private void switchToRanking() throws IOException {
    App.setRoot("Ranking"); 
}

@FXML
private void switchToCreditos() throws IOException {
    App.setRoot("Creditos");
}
     
 @FXML
private void sairDoJogo() {
    System.exit(0);
}
    @FXML
    private ImageView bgImage;
 
    @FXML
    private StackPane rootPane;
 
    @FXML
    public void initialize() {
        // Tenta pelo classpath primeiro
        var url = getClass().getResource("/imagens/camp_bg.png");
        System.out.println("Classpath URL: " + url);
 
        if (url != null) {
            bgImage.setImage(new Image(url.toExternalForm()));
        } else {
            // Fallback: caminho absoluto no disco
            File f = new File("src/main/resources/imagens/camp_bg.png");
            System.out.println("Arquivo existe? " + f.exists() + " | Path: " + f.getAbsolutePath());
            if (f.exists()) {
                bgImage.setImage(new Image(f.toURI().toString()));
            } else {
                System.out.println("❌ Imagem não encontrada em lugar nenhum!");
                return;
            }
        }
 
        bgImage.setFitWidth(1280);
        bgImage.setFitHeight(720);
        bgImage.setPreserveRatio(false);
        bgImage.toBack();
    }
}
