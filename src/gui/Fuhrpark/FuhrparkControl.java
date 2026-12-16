package gui.Fuhrpark;

import java.io.IOException;

import business.Auto;
import business.AutoModel;
import javafx.stage.Stage;
import ownUtil.Observer;

public class FuhrparkControl  {

	private AutoModel model;
	private FuhrparkView view;

	public FuhrparkControl(Stage primaryStage) {
		model = AutoModel.getInstance();
		view = new FuhrparkView(primaryStage, model, this);

	}


}
