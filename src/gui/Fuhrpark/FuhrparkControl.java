package gui.Fuhrpark;

import business.AutoModel;
import javafx.stage.Stage;

public class FuhrparkControl  {

	private AutoModel model;
	private FuhrparkView view;

	public FuhrparkControl(Stage primaryStage) {
		model = AutoModel.getInstance();
		view = new FuhrparkView(primaryStage, model, this);

	}


}
