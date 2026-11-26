package fileCreatorsHajSulaiman;

import java.io.IOException;

public class ConcreteReaderCreatorHajSulaiman extends ReaderCreatorHajSulaiman {

	@Override
	public ReaderProductHajSulaiman factoryMethod(String typ) throws IOException {
		if (typ.equals("csv")) {
			return new ConcreteReaderProductCsvHajSulaiman();
		} else {
			return new ConcreteReaderProductTxtHajSulaiman();
		}
	}

}
