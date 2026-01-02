package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import controllers.LayoutController;
import javafx.scene.layout.BorderPane;

public class Main extends Application {
	

	
	@Override
	public void start(Stage primaryStage) throws Exception {
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/layout.fxml"));
	    Parent root = loader.load();

	    // Initial page
	    LayoutController layoutController = loader.getController();
	    layoutController.setContent("/views/home.fxml");

	    Scene scene = new Scene(root,1100,750);
	    scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
	  
	    primaryStage.setScene(scene);
	    primaryStage.setTitle("Electro Shop");
	    primaryStage.show();
	}




	 



    public static void main(String[] args) {
        launch(args);
    }
}
