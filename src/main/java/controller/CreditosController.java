package controller;

import com.mycompany.avc.App;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CreditosController {
 
    @FXML
    private ImageView zoioImage;

    @FXML
    public void initialize() {
        var url = getClass().getResource("/imagens/zoio.png");
        if (url != null) {
            zoioImage.setImage(new Image(url.toExternalForm()));
        }
    }
    @FXML
    private void switchToMenu() throws IOException {
        App.setRoot("Menu");
    }
    
}