package uos.DelegationAPP;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class DelegationAPP extends Application{
	
	Pane root;
	Scene scene;
	Canvas canvas;
	GraphicsContext gc;

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		root = new Pane();
		scene = new Scene(root,800,600);
		primaryStage.setScene(scene);
		primaryStage.show();
		
		canvas = new Canvas(800,600);
		root.getChildren().add(canvas);
		gc = canvas.getGraphicsContext2D();
		gc.setFill(Color.LIGHTCYAN);
		gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
		
		
		
	}
	
}
