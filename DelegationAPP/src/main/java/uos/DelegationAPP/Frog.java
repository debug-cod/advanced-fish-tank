package uos.DelegationAPP;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public class Frog extends GameObject{
	
	public Frog(double x, double y, GraphicsContext gc) {
		super(x, y, gc);
		img = new Image(Frog.class.getResource("Green-frog.png").toExternalForm());
		// TODO Auto-generated constructor stub
	}
}
	

