package gui;

import java.io.IOException;

import business.Auto;
import business.AutoModel;
import javafx.stage.Stage;

public class AutoControl {

	AutoModel model;
	AutoView view;

	public AutoControl(Stage primaryStage) {
		model = new AutoModel();
		view = new AutoView(primaryStage, model, this);
	}

	public void nehmeAutoAuf(String kennzeichen, String typ, String modell, float preis, String[] vonBis) {
		try {

			model.setAuto(new Auto(kennzeichen, typ, modell, preis, vonBis));
			view.zeigeInformationsfensterAn("Das Auto wurde aufgenommen!");

		} catch (Exception exc) {
			view.zeigeFehlermeldungsfensterAn(exc.getMessage());
		}
	}

	public void leseAusDatei(String typ) {
		try {
			if ("csv".equals(typ)) {

				model.leseAusDatei();
				view.zeigeInformationsfensterAn("Das Auto wurde gelesen!");

			} else {
				view.zeigeInformationsfensterAn("Noch nicht implementiert!");
			}
		} catch (IOException exc) {
			view.zeigeFehlermeldungsfensterAn("IOException beim Lesen!");
		} catch (Exception exc) {
			view.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen!");
		}
	}

	public void schreibeAutoInCsvDatei() {
		try {

			model.schreibeAutoInCsvDatei();
			view.zeigeInformationsfensterAn("Die Autos wurden gespeichert!");

		} catch (IOException exc) {
			view.zeigeFehlermeldungsfensterAn("IOException beim Speichern!");
		} catch (Exception exc) {
			view.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Speichern!");
		}
	}
}
