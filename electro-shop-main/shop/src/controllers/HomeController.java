package controllers;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.Parent;
import javafx.scene.layout.GridPane;
import java.io.IOException;
import java.io.InputStream;

public class HomeController {

    @FXML private ImageView logoImage;
    @FXML private ImageView bannerImage;
    @FXML private ImageView userIcon;
    @FXML private Label bannerTitle;
    @FXML private Label bannerSubtitle;
    @FXML private Button bannerButton;
    @FXML private HBox dotsContainer;
    @FXML private FlowPane testimonialsContainer;
    @FXML private GridPane categoriesGrid;
    @FXML private ImageView cartIcon;


    private int currentBanner = 0;
    private Circle[] dots;

    private final BannerData[] banners = new BannerData[] {
        new BannerData("/images/banner-1.png", "📱 Offrez le Galaxy S24 \n– Élégance et puissance avec 30% de réduction", "Une idée cadeau parfaite avant la fin de l'offre", "Acheter maintenant"),
        new BannerData("/images/banner-2.png", "🎧 AirPods Pro \n– Liberté sans fil & son immersif", "Son haute qualité - Profitez de -20% dès maintenant", "Commander"),
        new BannerData("/images/banner-3.png", "🚀 Votre nouveau PC livré en 24h", "Livraison gratuite & rapide sur tous les modèles", "Découvrir")
    };

    @FXML
    public void initialize() {
       
        setupDots();
        updateBanner();
        startBannerSlider();
        loadTestimonials();
        loadCategories();

    }

    private void startBannerSlider() {
        Timeline slider = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            currentBanner = (currentBanner + 1) % banners.length;
            updateBanner();
        }));
        slider.setCycleCount(Timeline.INDEFINITE);
        slider.play();
    }

    private void updateBanner() {
        BannerData data = banners[currentBanner];
        setImage(bannerImage, data.imagePath);
        bannerTitle.setText(data.title);
        bannerSubtitle.setText(data.subtitle);
        bannerButton.setText(data.buttonText);
        updateDots();
    }

    private void setImage(ImageView imageView, String path) {
        InputStream stream = getClass().getResourceAsStream(path);
        if (stream != null) {
            imageView.setImage(new Image(stream));
        } else {
            System.err.println("❌ Image introuvable : " + path);
        }
    }

    private void setupDots() {
        dots = new Circle[banners.length];
        dotsContainer.getChildren().clear();

        for (int i = 0; i < banners.length; i++) {
            Circle dot = new Circle(5);
            dot.setFill(i == currentBanner ? Color.web("#ff6600") : Color.LIGHTGRAY);
            dots[i] = dot;
            dotsContainer.getChildren().add(dot);
        }
    }

    private void updateDots() {
        for (int i = 0; i < dots.length; i++) {
            dots[i].setFill(i == currentBanner ? Color.web("#ff6600") : Color.LIGHTGRAY);
        }
    }
    
    private void loadCategories() {
        String[] categoryNames = { "Smartphones", "Laptops", "Headphones", "Smartwatches" };
        String[] imagePaths = {
            "/images/Smartphones.png",
            "/images/Laptops.png",
            "/images/Headphones.png",
            "/images/Smartwatches.png"
        };
        categoriesGrid.getChildren().clear();

        addCategoryToGrid(categoryNames[0], imagePaths[0], 0, 0, 3, 1, 250, 60);

        // باقي الصور: نفس الصفوف، في العمود الثاني
        addCategoryToGrid(categoryNames[1], imagePaths[1], 1, 0, 1, 1, 200, 60);
        addCategoryToGrid(categoryNames[2], imagePaths[2], 1, 1, 1, 1, 200, 60);
        addCategoryToGrid(categoryNames[3], imagePaths[3], 1, 2, 1, 1, 200, 60);


        // تنظيم المسافات
        categoriesGrid.setHgap(15);
        categoriesGrid.setVgap(10);
    }

    private void addCategoryToGrid(String name, String imagePath, int col, int row, int rowspan, int colspan, int width, int height) {
        VBox card = new VBox(10);
        card.getStyleClass().add("category-card");
        card.setPrefWidth(220); // الهامش الداخلي للبطاقة
        card.setMaxWidth(250);
        card.setMinWidth(220); 
        card.setStyle("-fx-alignment: center;-fx-padding: 5;");
        
        ImageView imageView = new ImageView();
        imageView.setFitWidth(250);
        imageView.setFitHeight(height);
        imageView.setPreserveRatio(true);

        InputStream stream = getClass().getResourceAsStream(imagePath);
        if (stream != null) {
            imageView.setImage(new Image(stream));
        } else {
            System.err.println("Image not found: " + imagePath);
            return;
        }

        Label label = new Label(name);
        label.getStyleClass().add("category-label");

        card.getChildren().addAll(imageView, label);
        GridPane.setConstraints(card, col, row, colspan, rowspan);
        categoriesGrid.getChildren().add(card);
    }



    private void loadTestimonials() {
        testimonialsContainer.getChildren().clear();

        String[] names = {"STELLA LARSON", "NICK JHONSON", "OLGA IVANOVA","MOURAD AÏT"};
        String[] messages = {
            "“Super service et livraison rapide !”",
            "“Produit impeccable, je recommande.”",
            "“Très contente de mon achat !”" ,
            "“Service exceptionnel et prix imbattables !”"
        };
        String[] imagePaths = {
            "/images/client1.jpg",
            "/images/client2.jpg",
            "/images/client3.jpg",
            "/images/client4.jpg",

        };

        for (int i = 0; i < names.length; i++) {
            VBox card = new VBox(10);
            card.getStyleClass().add("testimonial-card");
            card.setPrefWidth(200);

            ImageView avatar = new ImageView();
            avatar.setFitWidth(80);
            avatar.setFitHeight(80);
            avatar.setPreserveRatio(true);
            Circle clip = new Circle(40, 40, 40); // centerX, centerY, radius
            avatar.setClip(clip);
            avatar.getStyleClass().add("testimonial-avatar");

            InputStream stream = getClass().getResourceAsStream(imagePaths[i]);
            if (stream != null) {
                avatar.setImage(new Image(stream));
            } else {
                System.err.println("❌ Image client introuvable : " + imagePaths[i]);
                continue; // Skip if image not found
            }

            Label name = new Label(names[i]);
            name.getStyleClass().add("testimonial-name");

            Label message = new Label(messages[i]);
            message.setWrapText(true);
            message.getStyleClass().add("testimonial-comment");

            card.getChildren().addAll(avatar, name, message);
            testimonialsContainer.getChildren().add(card);
        }
    }

    @FXML
    private void goToHome() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/home.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) logoImage.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    @FXML
    private void goToProducts() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/products.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) logoImage.getScene().getWindow();
        stage.setScene(new Scene(root));
    }

    private static class BannerData {
        String imagePath, title, subtitle, buttonText;
        BannerData(String i, String t, String s, String b) {
            imagePath = i; title = t; subtitle = s; buttonText = b;
        }
    }

    private static class TestimonialData {
        String message, author;
        TestimonialData(String m, String a) {
            message = m; author = a;
        }
    }
}
