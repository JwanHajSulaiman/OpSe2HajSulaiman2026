package fileCreatorsHajSulaiman;

import java.io.IOException;

abstract public class ReaderProductHajSulaiman {
	abstract public String[] leseAusDatei() throws IOException;
	
	abstract public void schliesseDatei() throws IOException;
}
