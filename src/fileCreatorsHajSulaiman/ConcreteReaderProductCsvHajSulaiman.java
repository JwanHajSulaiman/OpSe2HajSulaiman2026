package fileCreatorsHajSulaiman;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteReaderProductCsvHajSulaiman extends ReaderProductHajSulaiman {
	
	private BufferedReader ein;

	public ConcreteReaderProductCsvHajSulaiman() throws IOException {
		this.ein = new BufferedReader(new FileReader("Auto.csv"));
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		return this.ein.readLine().split(";");
	}

	@Override
	public void schliesseDatei() throws IOException {
		this.ein.close();
	}

}
