package guiFahrzeugübersicht;

import business.AutovermietungModel;
import javafx.stage.Stage;

public class FahrzeuguebersichtControl {
	private FahrzeuguebersichtView fahrzeuguebersichtView;
	private AutovermietungModel autosModel;

	public FahrzeuguebersichtControl(Stage primaryStage) {
		this.autosModel = new AutovermietungModel();
		this.fahrzeuguebersichtView = new FahrzeuguebersichtView(this, primaryStage, autosModel);
	}
}
