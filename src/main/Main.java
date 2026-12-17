package main;

import gui.Fuhrpark.FuhrparkControl;
import gui.guiAutos.AutoControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	 // Testfall: E-AR-234, Opel, Corsa, 65,
	// 20261214_20261216, 20261217_20261222
	@Override
	public void start(Stage primaryStage) {
		new AutoControl(primaryStage);
		new FuhrparkControl(new Stage());
	}

	public static void main(String[] args) {
		launch(args);
	}
}
