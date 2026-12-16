package gui.Fuhrpark;

import business.AutoModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.Observer;

public class FuhrparkView implements Observer {

	private AutoModel model;
	private FuhrparkControl control;

	public FuhrparkView(Stage primaryStage, AutoModel model, FuhrparkControl control) {

		this.model = model;
		this.control = control;

		Scene scene = new Scene(this.pane, 700, 340);
		primaryStage.setScene(scene);
		primaryStage.setTitle("Verwaltung einer Autovermietung");
		primaryStage.show();
		this.initKomponenten();
		model.addObserver(this);
	}

	// ---Anfang Attribute der grafischen Oberflaeche---
	private Pane pane = new Pane();
	private Label lblAnzeige = new Label("Anzeige");
	private TextArea txtAnzeige = new TextArea();


	private void initKomponenten() {
		Font font = new Font("Arial", 24);
		lblAnzeige.setLayoutX(400);
		lblAnzeige.setLayoutY(40);
		lblAnzeige.setFont(font);
		lblAnzeige.setStyle("-fx-font-weight: bold;");
		pane.getChildren().add(lblAnzeige);

		// Textbereich
		txtAnzeige.setEditable(false);
		txtAnzeige.setLayoutX(400);
		txtAnzeige.setLayoutY(90);
		txtAnzeige.setPrefWidth(270);
		txtAnzeige.setPrefHeight(185);
		pane.getChildren().add(txtAnzeige);
	}

	private void zeigeAutosAn() {
		if (this.model.getAuto() != null) {
			txtAnzeige.setText(this.model.getAuto().gibAutoZurueck(' '));
		} else {
			zeigeInformationsfensterAn("Bisher wurde kein Auto aufgenommen!");
		}
	}

	public void zeigeInformationsfensterAn(String meldung) {
		new MeldungsfensterAnzeiger(AlertType.INFORMATION, "Information", meldung).zeigeMeldungsfensterAn();
	}

	public void zeigeFehlermeldungsfensterAn(String meldung) {
		new MeldungsfensterAnzeiger(AlertType.ERROR, "Fehler", meldung).zeigeMeldungsfensterAn();
	}
	
	@Override
	public void update() {
		zeigeAutosAn();
	}

}
