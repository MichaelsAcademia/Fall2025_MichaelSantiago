package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class Header extends HBox {

	final Image IMG = new Image("logo.png");
	
	public Header() {
		this.setAlignment(Pos.CENTER);
		this.setSpacing(20);
		this.setPadding(new Insets(20, 20, 20, 20));
		
		ImageView logoView = new ImageView(IMG);
		logoView.setFitHeight(80);
		logoView.setPreserveRatio(true);
		
		Label titleLabel = new Label("Employment Application");
		titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
		
		getChildren().addAll(logoView, titleLabel);
	}
	
}
