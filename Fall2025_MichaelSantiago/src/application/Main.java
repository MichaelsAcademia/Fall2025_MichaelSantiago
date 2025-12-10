package application;
	
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.control.Alert;

public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {
			VBox root = new VBox();
			root.setAlignment(Pos.TOP_CENTER);
			
			Header header = new Header();
			PersonalInfo pInfo = new PersonalInfo();
			EmploymentInfo eInfo = new EmploymentInfo();
			
			root.getChildren().add(header);
			root.getChildren().add(pInfo);
			root.getChildren().add(eInfo);
			
			Button submitBtn = new Button("Submit Application");
			submitBtn.setStyle("-fx-font-size: 16pt; -fx-padding: 10px 20px;");
			
			root.getChildren().add(submitBtn);
			
			submitBtn.setOnAction(e -> {
				 try {
					int applicantId = ApplicantDao.saveApplicant(pInfo);
					
					System.out.println("Applicant ID: " + applicantId);
					
					if (applicantId == 0)
						throw new Exception("Error saving applicant info.");

					boolean success = EmploymentDao.saveEmployment(eInfo, applicantId);
					if (!success)
						throw new Exception("Error saving employment info.");
					
					Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
					alert.setTitle("Success");
					alert.setHeaderText("Application submitted successfully!");
					alert.showAndWait();
				} catch (Exception ex) {
					Alert alert = new Alert(Alert.AlertType.ERROR);
					alert.setTitle("DB Error");
					alert.setHeaderText("Error saving to database: " + ex.getMessage());
					alert.showAndWait();
				}
			 });
			
			Scene scene = new Scene(root,710,800);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.setResizable(false);
			primaryStage.setTitle("Final Exam");
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
