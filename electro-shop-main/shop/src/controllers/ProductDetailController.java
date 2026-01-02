package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import controllers.ProductListController.Product;

public class ProductDetailController {

    @FXML private ImageView mainImage;
    @FXML private Label titleLabel;
    @FXML private Label ratingLabel;
    @FXML private Label descriptionLabel;
    @FXML private Label priceLabel;
    @FXML private Label oldPriceLabel;
    @FXML private Label brandLabel;
    @FXML private Label colorLabel;
    @FXML private Label categoryLabel;

    public void setProduct(Product product) {
        titleLabel.setText(product.title);
        descriptionLabel.setText(product.description);
        priceLabel.setText(product.price);
        oldPriceLabel.setText("$409.99"); // السعر القديم ثابت أو يمكن توليده
        mainImage.setImage(new Image(getClass().getResourceAsStream(product.imagePath)));
        ratingLabel.setText("★ " + product.rating);

        brandLabel.setText("Generic");
        colorLabel.setText("Multi");
        categoryLabel.setText(product.category);
    }
}
