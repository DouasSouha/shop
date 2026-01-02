package controllers;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.InputStream;

public class NavbarController {

    @FXML private ImageView logoImage;
    @FXML private ImageView userIcon;
    @FXML private ImageView cartIcon;
    @FXML private ImageView favorisIcon;

    @FXML
    public void initialize() {
        setImage(logoImage, "/images/logo.png");
        setImage(userIcon, "/images/user-icon.png");
        setImage(cartIcon, "/images/cart.png");
        setImage(favorisIcon, "/images/favoris.png");
    }

    private void setImage(ImageView imageView, String path) {
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream != null) {
            imageView.setImage(new Image(stream));
        } else {
            System.err.println("❌ Image introuvable : " + path);
        }
    }

    // Actions de navigation (si tu veux)
    @FXML
    private void goToHome() {
        LayoutController main = LayoutManager.getMainController();
        main.setContent("/views/home.fxml");
    }

    @FXML
    private void goToProducts() {
        LayoutController main = LayoutManager.getMainController();
        main.setContent("/views/products.fxml");
    }
}
