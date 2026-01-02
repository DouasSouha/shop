package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;

public class ProductListController {

    @FXML private FlowPane productsContainer;
    @FXML private Label categoryLabel;

    public static class Product {
        public String title, description, price, imagePath, category;
        public double rating;

        public Product(String title, String description, String price, String imagePath, String category, double rating) {
            this.title = title;
            this.description = description;
            this.price = price;
            this.imagePath = imagePath;
            this.category = category;
            this.rating = rating;
        }
    }

    private final List<Product> allProducts = List.of(
        new Product("Apple AirPods Pro", "Apple AirPods Pro (2nd Gen) with M...", "$399.99", "/images/AirPods.png", "Headphones", 4.5),
        new Product("Bose QuietComfort 45", "Noise cancelling headphones", "$329.99", "/images/bose.png", "Headphones", 5),
        new Product("Samsung Galaxy S23", "Latest Android flagship", "$799.99", "/images/galaxy.png", "Smartphones", 4)
    );

    @FXML
    public void initialize() {
        categoryLabel.setText("Tous les produits");
        loadProducts("Tous les produits");
    }

    private void loadProducts(String categoryFilter) {
        productsContainer.getChildren().clear();

        for (Product p : allProducts) {
            if (categoryFilter.equals("Tous les produits") || p.category.equals(categoryFilter)) {

                VBox card = new VBox(6);
                card.setAlignment(Pos.TOP_LEFT);
                card.setPadding(new Insets(10));
                card.getStyleClass().add("product-card");

                // ---------- Image + Favorite icon ----------
                ImageView productImage = new ImageView(new Image(getClass().getResourceAsStream(p.imagePath)));
                productImage.setFitHeight(130);
                productImage.setPreserveRatio(true);

                ImageView favoriteIcon = new ImageView(new Image(getClass().getResourceAsStream("/images/favoris.png")));
                favoriteIcon.getStyleClass().add("favorite-icon");

                StackPane imagePane = new StackPane(productImage, favoriteIcon);
                imagePane.setPrefSize(200, 140);
                StackPane.setAlignment(favoriteIcon, Pos.TOP_RIGHT);
                StackPane.setMargin(favoriteIcon, new Insets(-70, -70, 0, 0));

                // ---------- Text Elements ----------
                Label title = new Label(p.title);
                title.getStyleClass().add("product-title");

                Label desc = new Label(p.description);
                desc.getStyleClass().add("product-description");

                // ---------- Star rating ----------
                int fullStars = (int) p.rating;
                boolean halfStar = (p.rating - fullStars) >= 0.5;
                StringBuilder stars = new StringBuilder();
                for (int i = 0; i < fullStars; i++) stars.append("★");
                if (halfStar) stars.append("☆");
                while (stars.length() < 5) stars.append("☆");

                Label ratingValue = new Label(String.valueOf(p.rating));
                ratingValue.getStyleClass().add("product-rating-text");

                Label ratingStars = new Label(stars.toString());
                ratingStars.getStyleClass().add("product-rating-stars");

                HBox ratingBox = new HBox(5, ratingValue, ratingStars);
                ratingBox.setAlignment(Pos.CENTER_LEFT);

                // ---------- Price + Button ----------
                Label price = new Label(p.price);
                price.getStyleClass().add("product-price");

                Button addButton = new Button("Buy now");
                addButton.getStyleClass().add("add-button");
                Region spacer = new Region();
                HBox.setHgrow(spacer, javafx.scene.layout.Priority.ALWAYS);

                HBox priceBox = new HBox(10, price, spacer, addButton);
                priceBox.setAlignment(Pos.CENTER);

                // ---------- Assemble card ----------
                card.getChildren().addAll(imagePane, title, desc, ratingBox, priceBox);
                productsContainer.getChildren().add(card);

                // ---------- Open Detail Page on click ----------
                card.setOnMouseClicked(event -> {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/product_detail.fxml"));
                        Parent detailRoot = loader.load();

                        ProductDetailController detailController = loader.getController();
                        detailController.setProduct(p);

                        Stage stage = new Stage();
                        stage.setScene(new Scene(detailRoot));
                        stage.setTitle(p.title);
                        stage.show();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            }
        }
    }
 // Category filters
    @FXML private void showTous() {
        categoryLabel.setText("Tous les produits");
        loadProducts("Tous les produits");
    }

    @FXML private void showSmartphones() {
        categoryLabel.setText("Smartphones");
        loadProducts("Smartphones");
    }

    @FXML private void showLaptops() {
        categoryLabel.setText("Laptops");
        loadProducts("Laptops");
    }

    @FXML private void showHeadphones() {
        categoryLabel.setText("Headphones");
        loadProducts("Headphones");
    }

    @FXML private void showSmartwatches() {
        categoryLabel.setText("Smartwatches");
        loadProducts("Smartwatches");
    }
}
