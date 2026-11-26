package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import fileCreatorsHajSulaiman.ConcreteReaderCreatorHajSulaiman;
import fileCreatorsHajSulaiman.ReaderCreatorHajSulaiman;
import fileCreatorsHajSulaiman.ReaderProductHajSulaiman;

public class AutoModel {

	private Auto auto;

	public AutoModel() {

	}

	public Auto getAuto() {
		return auto;
	}

	public void setAuto(Auto auto) {
		this.auto = auto;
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
}
