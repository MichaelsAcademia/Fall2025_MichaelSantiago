package application;

import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class PersonalInfo extends GridPane {

	TextField nameField = new TextField();
	TextField addressField = new TextField();
	TextField contactField = new TextField();
	TextField emailField = new TextField();
	ComboBox<String> educationField = new ComboBox<>();
	ToggleGroup genderGroup = new ToggleGroup();
	
	public String getFullName() {
		
		if (nameField.getText().trim().isEmpty())
			throw new IllegalArgumentException("Full Name is required.");
		
		return nameField.getText().trim();
	}

	public String getCurrentAddress() {
		
		if (nameField.getText().trim().isEmpty())
			throw new IllegalArgumentException("Address is required.");
		
		return addressField.getText().trim();
	}

	public String getContactNumber() {
		
		if (contactField.getText().trim().isEmpty())
			throw new IllegalArgumentException("Contact Number is required.");
		
		return contactField.getText().trim();
	}

	public String getEmailAddress() {
		
		if (emailField.getText().trim().isEmpty())
			throw new IllegalArgumentException("Email is required.");
		
		return emailField.getText().trim();
	}

	public String getHighestEducationalAttainment() {
		
		if (educationField.getValue().trim().isEmpty())
			throw new IllegalArgumentException("Education is required.");
		
		return educationField.getValue().trim();
	}

	public String getGender() {
		
		if (genderGroup.getSelectedToggle() == null)
			throw new IllegalArgumentException("Gender is required.");
		
		return ((RadioButton) genderGroup.getSelectedToggle()).getText().trim();
	}

	public PersonalInfo() {
		// layout settings
		this.setPadding(new Insets(0, 20, 20, 20));
		this.setVgap(15);
		this.setHgap(10);

        // personal info
        Text personalInfoTitle = new Text("Personal Information");
        personalInfoTitle.setFont(Font.font("Tahoma", 20));
        personalInfoTitle.setUnderline(true);
        this.add(personalInfoTitle, 0, 0, 2, 1);
        

        // full name
        Label nameLabel = new Label("Full Name:");
        this.add(nameLabel, 0, 1);
        nameField.setPromptText("e.g., John Doe");
        this.add(nameField, 1, 1);
        GridPane.setColumnSpan(nameField, GridPane.REMAINING);

        // current address
        Label addressLabel = new Label("Current Address:");
        this.add(addressLabel, 0, 2);
        addressField.setPromptText("e.g., 123 Main St, City, Country");
        this.add(addressField, 1, 2);
        GridPane.setColumnSpan(addressField, GridPane.REMAINING);

        // contact number
        Label contactLabel = new Label("Contact Number:");
        this.add(contactLabel, 0, 3);
        contactField.setPromptText("e.g., 234567890");
        this.add(contactField, 1, 3);

        // email address
        Label emailLabel = new Label("Email Address:");
        this.add(emailLabel, 2, 3);
        emailField.setPromptText("e.g., john.doe@email.com");
        this.add(emailField, 3, 3);

        // highest education
        Label educationLabel = new Label("Highest Education Attainment:");
        educationLabel.setWrapText(true);
        this.add(educationLabel, 0, 5);
        educationField.setPromptText("Select Education Level");
        educationField.getItems().addAll(
			"College Diploma",
			"Bachelor's Degree",
			"Master's Degree"
		);
        this.add(educationField, 0, 6);

        // Gender selection
        Label genderLabel = new Label("Gender:");
        this.add(genderLabel, 2, 5);
        
        RadioButton maleBtn = new RadioButton("Male");
        maleBtn.setToggleGroup(genderGroup);
        
        RadioButton femaleBtn = new RadioButton("Female");
        femaleBtn.setToggleGroup(genderGroup);
        
        RadioButton otherBtn = new RadioButton("Other");
        otherBtn.setToggleGroup(genderGroup);
        
        HBox genderBox = new HBox(10, maleBtn, femaleBtn, otherBtn);
        this.add(genderBox, 2, 6);
	}
}
