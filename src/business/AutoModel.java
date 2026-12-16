package business;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Vector;

import fileCreatorsHajSulaiman.ConcreteReaderCreatorHajSulaiman;
import fileCreatorsHajSulaiman.ReaderCreatorHajSulaiman;
import fileCreatorsHajSulaiman.ReaderProductHajSulaiman;
import ownUtil.Observable;
import ownUtil.Observer;

public class AutoModel implements Observable {
	
	private static AutoModel instance;
	
	private Auto auto;

	private Vector<Observer> observers = new Vector<Observer>();
	
	private AutoModel() {

	}
	
	public static AutoModel getInstance() {
		if (instance == null) instance = new AutoModel();
		return instance;
	}

	public Auto getAuto() {
		return auto;
	}

	public void setAuto(Auto auto) {
		this.auto = auto;
		notifyObservers();
	}

	public void leseAusDatei(String typ) throws IOException {
		ReaderCreatorHajSulaiman creator = new ConcreteReaderCreatorHajSulaiman();
		
		ReaderProductHajSulaiman reader = creator.factoryMethod(typ);
		String[] zeile = reader.leseAusDatei();
		this.setAuto(new Auto(zeile[0], zeile[1], zeile[2], Float.parseFloat(zeile[3]), zeile[4].split("_")));
		reader.schliesseDatei();
	}

	public void schreibeAutoInCsvDatei() throws IOException {
		BufferedWriter aus = new BufferedWriter(new FileWriter("AutosAusgabe.csv", true));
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
		for (Observer obs : observers) obs.update();
	}
}
