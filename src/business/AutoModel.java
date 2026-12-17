package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Vector;

import fileCreatorsHajSulaiman.ConcreteReaderCreatorHajSulaiman;
import fileCreatorsHajSulaiman.ReaderCreatorHajSulaiman;
import fileCreatorsHajSulaiman.ReaderProductHajSulaiman;
import ownUtil.Observable;
import ownUtil.Observer;

public class AutoModel implements Observable {

	private static AutoModel instance;

	private ArrayList<Auto> autos = new ArrayList<>();

	private Vector<Observer> observers;

	public AutoModel() {
		this.observers = new Vector<Observer>();
	}

	public static AutoModel getInstance() {
		if (instance == null)
			instance = new AutoModel();
		return instance;
	}

	public ArrayList<Auto> getAutos() {
		return autos;
	}

	public void addAuto(Auto auto) {
		this.autos.add(auto);
		notifyObservers();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorHajSulaiman creator = new ConcreteReaderCreatorHajSulaiman();

		ReaderProductHajSulaiman reader = creator.factoryMethod(typ);
		String[] zeile = reader.leseAusDatei();
		this.addAuto(new Auto(zeile[0], zeile[1], zeile[2], Float.parseFloat(zeile[3]), zeile[4].split("_")));
		reader.schliesseDatei();
	}

	public void schreibeAutoInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("AutosAusgabe.csv", false));
		for (Auto auto : autos)
			aus.write(auto.gibAutoZurueck(';'));
		aus.close();
	}

	@Override
	public void addObserver(Observer obs) {
		observers.add(obs);
	}

	@Override
	public void removeObserver(Observer obs) {
		observers.remove(obs);
	}

	@Override
	public void notifyObservers() {
		for (Observer obs : observers)
			obs.update();
	}
}
