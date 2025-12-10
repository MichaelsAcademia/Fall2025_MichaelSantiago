package application;

import java.sql.Date;

import javafx.geometry.Insets;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class EmploymentInfo extends GridPane {

	DatePicker datePicker = new DatePicker();
	TextField positionField = new TextField();
	TextField salaryField = new TextField();
	ToggleGroup authGroup = new ToggleGroup();
	ToggleGroup relativesGroup = new ToggleGroup();
	TextField explainField = new TextField();

	public Date getDatePicker() {
		
		if (datePicker.getValue().toString().isEmpty())
			throw new IllegalArgumentException("Date is required.");
		
		Date selectedDate = Date.valueOf(datePicker.getValue());
		
		return selectedDate;
	}

	public String getPositionField() {
		
		if (positionField.getText().isEmpty())
			throw new IllegalArgumentException("Position is required.");
		
		return positionField.getText().trim();
	}

	public Float getSalaryField() {
		
		if (salaryField.getText().isEmpty())
			throw new IllegalArgumentException("Salary is required.");

		return (Float.parseFloat(salaryField.getText().trim()));
	}

	public Boolean getAuthGroup() {
		
		if (((RadioButton) authGroup.getSelectedToggle()).getText().isEmpty())
			throw new IllegalArgumentException("Authorized check is required.");
		
		Boolean isAuthorized = ((RadioButton) authGroup.getSelectedToggle()).getText().trim().equals("Yes") ? true : false;
		
		return isAuthorized;
	}

	public Boolean getRelativesGroup() {
		
		if (((RadioButton) relativesGroup.getSelectedToggle()).getText().isEmpty())
			throw new IllegalArgumentException("Relatives check is required.");
		
		Boolean hasRelatives = ((RadioButton) relativesGroup.getSelectedToggle()).getText().trim().equals("Yes") ? true : false;
		
		return hasRelatives;
	}

	public String getExplainField() {
		return explainField.getText().trim().isEmpty() ? "" : explainField.getText().trim();
	}

	public EmploymentInfo() {
		// layout settings
		this.setPadding(new Insets(0, 20, 50, 20));
		this.setVgap(15);
		this.setHgap(10);
		
		// employment info
        Text employmentTitle = new Text("Employment Eligibility");
        employmentTitle.setFont(Font.font("Tahoma", 20));
        employmentTitle.setUnderline(true);
		this.add(employmentTitle, 0, 0);

        Label dateLabel = new Label("Date Available:");
        this.add(dateLabel, 0, 1);
        datePicker.setPromptText("YYYY-MM-DD");
        this.add(datePicker, 1, 1);
        
        Label positionLabel = new Label("Desired Position:");
        this.add(positionLabel, 2, 1);
        positionField.setPromptText("e.g., Software Engineer");
        this.add(positionField, 3, 1);

        Label salaryLabel = new Label("Desired Salary:");
        this.add(salaryLabel, 0, 3);
        salaryField.setPromptText("e.g., 52000.00");
        this.add(salaryField, 1, 3);
        GridPane.setColumnSpan(salaryField, GridPane.REMAINING);

        Label authorizedLabel = new Label("Legally authorized to work in the country?");
        authorizedLabel.setWrapText(true);
        this.add(authorizedLabel, 0, 4);
        RadioButton yesAuth = new RadioButton("Yes");
        yesAuth.setToggleGroup(authGroup);
        RadioButton noAuth = new RadioButton("No");
        noAuth.setToggleGroup(authGroup);
        HBox authBox = new HBox(10, yesAuth, noAuth);
        this.add(authBox, 0, 5);

        Label relativesLabel = new Label("Do you have relatives working here?");
        this.add(relativesLabel, 0, 6);
        RadioButton yesRel = new RadioButton("Yes");
        yesRel.setToggleGroup(relativesGroup);
        RadioButton noRel = new RadioButton("No");
        noRel.setToggleGroup(relativesGroup);
        HBox relativesBox = new HBox(10, yesRel, noRel);
        this.add(relativesBox, 0, 7);

        Label explainLabel = new Label("If yes, please explain further:");
        this.add(explainLabel, 0, 8);
        this.add(explainField, 1, 8);
        GridPane.setColumnSpan(explainField, GridPane.REMAINING);
	}
	
}
