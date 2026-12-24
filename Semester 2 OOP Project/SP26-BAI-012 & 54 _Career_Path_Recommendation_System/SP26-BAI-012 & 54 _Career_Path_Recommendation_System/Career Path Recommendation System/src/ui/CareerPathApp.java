package ui;

import java.io.IOException;
import java.util.ArrayList;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Career;
import model.RecommendationResult;
import model.Student;
import service.FileService;
import service.RecommendationService;

public class CareerPathApp extends Application {

    private Stage stage;

       private final RecommendationService recommendationService = new RecommendationService();
    private final FileService fileService = new FileService();
    private Student currentStudent;

    private final ArrayList<CheckBox> interestCheckBoxes = new ArrayList<>();
    private final ArrayList<CheckBox> skillCheckBoxes = new ArrayList<>();

    private final TextField nameField = new TextField();
    private final TextField ageField = new TextField();
    private final ComboBox<String> educationBox = new ComboBox<>();
    private final TextField degreeField = new TextField();

    private static final String[] INTEREST_OPTIONS = {
        "Artificial Intelligence",
        "Mathematics and Statistics",
        "Data Analysis",
        "Problem Solving",
        "Software Development",
        "Web Development",
        "Research and Innovation",
        "Designing and Creativity",
        "Cybersecurity",
        "Working with Technology"
    };

    private static final String[] SKILL_OPTIONS = {
        "Programming",
        "Logical Thinking",
        "Mathematics",
        "Statistics",
        "Communication",
        "Problem Solving",
        "Analytical Thinking",
        "Creativity",
        "Database Knowledge",
        "Web Development"
    };

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Career Path Recommendation System");

        educationBox.getItems().addAll("High School / Matric", "Intermediate / FSc / A-Level", "Undergraduate (BS)", "Graduate (MS/MPhil)");
        educationBox.setValue("Undergraduate (BS)");
        educationBox.setMaxWidth(Double.MAX_VALUE);

        for (String interest : INTEREST_OPTIONS) {
            interestCheckBoxes.add(new CheckBox(interest));
        }
        for (String skill : SKILL_OPTIONS) {
            skillCheckBoxes.add(new CheckBox(skill));
        }

        showWelcomeScreen();
        this.stage.show();
    }

        private void showWelcomeScreen() {
        VBox root = new VBox(18);
        root.setPadding(new Insets(40));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f8f9fc;");

        Label title = new Label("Career Path Recommendation System");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label subtitle = new Label(
            "Discover suitable tech and design career paths based on your\n"
            + "personal interests and existing skills."
        );
        subtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #555555; -fx-text-alignment: center;");

        Button startBtn = createStyledButton("Start Assessment", "#3b82f6");
        Button recordsBtn = createStyledButton("View Saved Records", "#64748b");
        Button exitBtn = createStyledButton("Exit", "#ef4444");

        startBtn.setPrefWidth(220);
        recordsBtn.setPrefWidth(220);
        exitBtn.setPrefWidth(220);

        startBtn.setOnAction(e -> {
            resetAssessment();
            showStudentInfoScreen();
        });
        recordsBtn.setOnAction(e -> showSavedRecordsScreen());
        exitBtn.setOnAction(e -> Platform.exit());

        Label disclaimer = new Label("Note: Recommendations are rule-based suggestions, not guaranteed career predictions.");
        disclaimer.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d;");

        root.getChildren().addAll(title, subtitle, startBtn, recordsBtn, exitBtn, disclaimer);
        stage.setScene(new Scene(root, 680, 500));
    }

   
    private void showStudentInfoScreen() {
        VBox root = new VBox(20);
        root.setPadding(new Insets(35));
        root.setStyle("-fx-background-color: #f8f9fc;");

        Label heading = new Label("Step 1 of 3: Student Information");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(14);
        form.setPadding(new Insets(10, 0, 10, 0));

        nameField.setPromptText("e.g., Ayesha Khan");
        ageField.setPromptText("e.g., 19");
        degreeField.setPromptText("e.g., BS Artificial Intelligence");

        form.add(new Label("Full Name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("Age:"), 0, 1);
        form.add(ageField, 1, 1);
        form.add(new Label("Education Level:"), 0, 2);
        form.add(educationBox, 1, 2);
        form.add(new Label("Degree / Field of Study:"), 0, 3);
        form.add(degreeField, 1, 3);

        nameField.setPrefWidth(320);

        Button backBtn = createStyledButton("Back", "#64748b");
        Button nextBtn = createStyledButton("Next: Interests", "#3b82f6");

        backBtn.setOnAction(e -> showWelcomeScreen());
        nextBtn.setOnAction(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText().trim());
                String edu = educationBox.getValue();
                String degree = degreeField.getText();

                currentStudent = new Student(name, age, edu, degree);
                showInterestScreen();
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Age", "Please enter a valid whole number for age (10–100).");
            } catch (IllegalArgumentException ex) {
                showAlert(Alert.AlertType.ERROR, "Invalid Input", ex.getMessage());
            }
        });

        HBox buttons = new HBox(12, backBtn, nextBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(heading, form, buttons);
        stage.setScene(new Scene(root, 680, 500));
    }
        private void showInterestScreen() {
           VBox root = new VBox(18);
        root.setPadding(new Insets(35));
        root.setStyle("-fx-background-color: #f8f9fc;");

        Label heading = new Label("Step 2 of 3: Select Your Interests");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label hint = new Label("Choose topics you enjoy exploring (even if you don't have the skill yet).");
        hint.setStyle("-fx-text-fill: #555555;");

        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(12);
        grid.setPadding(new Insets(10, 0, 10, 0));

        for (int i = 0; i < interestCheckBoxes.size(); i++) {
            grid.add(interestCheckBoxes.get(i), i % 2, i / 2);
        }

        Button backBtn = createStyledButton("Back", "#64748b");
        Button clearBtn = createStyledButton("Clear", "#f59e0b");
        Button nextBtn = createStyledButton("Next: Skills", "#3b82f6");

        backBtn.setOnAction(e -> showStudentInfoScreen());
        clearBtn.setOnAction(e -> {
            for (CheckBox cb : interestCheckBoxes) {
                cb.setSelected(false);
            }
        });
        nextBtn.setOnAction(e -> {
            currentStudent.getInterests().clear();
            for (CheckBox cb : interestCheckBoxes) {
                if (cb.isSelected()) {
                    currentStudent.addInterest(cb.getText());
                }
            }
            if (currentStudent.getInterests().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "No Interests Selected", "Please select at least one interest to continue.");
                return;
            }
            showSkillsScreen();
        });

        HBox buttons = new HBox(12, backBtn, clearBtn, nextBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(heading, hint, grid, buttons);
        stage.setScene(new Scene(root, 680, 500));
    }

        private void showSkillsScreen() {
        VBox root = new VBox(18);
        root.setPadding(new Insets(35));
        root.setStyle("-fx-background-color: #f8f9fc;");

        Label heading = new Label("Step 3 of 3: Select Your Current Skills");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label hint = new Label("Choose skills you already feel comfortable practicing today.");
        hint.setStyle("-fx-text-fill: #555555;");

        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(12);
        grid.setPadding(new Insets(10, 0, 10, 0));

        for (int i = 0; i < skillCheckBoxes.size(); i++) {
            grid.add(skillCheckBoxes.get(i), i % 2, i / 2);
        }

        Button backBtn = createStyledButton("Back", "#64748b");
        Button clearBtn = createStyledButton("Clear", "#f59e0b");
        Button recommendBtn = createStyledButton("Get Recommendations", "#10b981");

        backBtn.setOnAction(e -> showInterestScreen());
        clearBtn.setOnAction(e -> {
            for (CheckBox cb : skillCheckBoxes) {
                cb.setSelected(false);
            }
        });
        recommendBtn.setOnAction(e -> {
            currentStudent.getSkills().clear();
            for (CheckBox cb : skillCheckBoxes) {
                if (cb.isSelected()) {
                    currentStudent.addSkill(cb.getText());
                }
            }
            if (currentStudent.getSkills().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "No Skills Selected", "Please select at least one skill to generate recommendations.");
                return;
            }

            
            ArrayList<RecommendationResult> results = recommendationService.recommend(currentStudent);
            currentStudent.setRecommendations(results);

            try {
                
                fileService.saveRecord(currentStudent);
            } catch (IOException ex) {
                showAlert(Alert.AlertType.ERROR, "Save Error", "Recommendations generated, but failed to save to file: " + ex.getMessage());
            }

            showResultsScreen(results);
        });

        HBox buttons = new HBox(12, backBtn, clearBtn, recommendBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(heading, hint, grid, buttons);
        stage.setScene(new Scene(root, 680, 500));
    }

        private void showResultsScreen(ArrayList<RecommendationResult> results) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(28));
        root.setStyle("-fx-background-color: #f8f9fc;");

        Label heading = new Label("Career Recommendations for " + currentStudent.getName());
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label studentInfo = new Label(currentStudent.getSummary());
        studentInfo.setStyle("-fx-text-fill: #555555;");

        VBox cardsBox = new VBox(12);
        cardsBox.setPadding(new Insets(6));

        if (results.isEmpty()) {
            Label noMatch = new Label(
                "No strong career match was found based on your current selections.\n"
                + "Try exploring a few more interests or building additional foundational skills."
            );
            noMatch.setStyle("-fx-font-size: 14px; -fx-text-fill: #b45309; -fx-padding: 15;");
            cardsBox.getChildren().add(noMatch);
        } else {
            for (int i = 0; i < results.size(); i++) {
                RecommendationResult r = results.get(i);
                Career c = r.getCareer();

                VBox card = new VBox(6);
                card.setPadding(new Insets(14));
                card.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 6; -fx-background-radius: 6;");

                Label rankTitle = new Label("#" + (i + 1) + "  " + c.getTitle() + "  (Match Score: " + r.getScore() + ")");
                rankTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1e40af;");

                Label desc = new Label(c.getDescription());
                desc.setWrapText(true);

                String matchedInt = r.getMatchedInterests().isEmpty() ? "None" : String.join(", ", r.getMatchedInterests());
                String matchedSki = r.getMatchedSkills().isEmpty() ? "None" : String.join(", ", r.getMatchedSkills());

                Label whyMatch = new Label("Why it matches:\n  • Interests: " + matchedInt + "\n  • Skills: " + matchedSki);
                whyMatch.setWrapText(true);

                Label learnSkills = new Label("Skills to learn next: " + String.join(", ", c.getSkillsToLearn()));
                learnSkills.setWrapText(true);

                Label topics = new Label("Beginner topics: " + String.join(", ", c.getLearningTopics()));
                topics.setWrapText(true);

                card.getChildren().addAll(rankTitle, desc, whyMatch, learnSkills, topics);
                cardsBox.getChildren().add(card);
            }
        }

        ScrollPane scrollPane = new ScrollPane(cardsBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(330);

        Label disclaimer = new Label("Disclaimer: These recommendations are rule-based suggestions for guidance, not guaranteed career outcomes.");
        disclaimer.setStyle("-fx-font-size: 11px; -fx-text-fill: #7f8c8d;");

        Button newBtn = createStyledButton("New Assessment", "#3b82f6");
        Button recordsBtn = createStyledButton("View Saved Records", "#64748b");
        Button homeBtn = createStyledButton("Home", "#475569");

        newBtn.setOnAction(e -> {
            resetAssessment();
            showStudentInfoScreen();
        });
        recordsBtn.setOnAction(e -> showSavedRecordsScreen());
        homeBtn.setOnAction(e -> showWelcomeScreen());

        HBox buttons = new HBox(12, homeBtn, recordsBtn, newBtn);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(heading, studentInfo, scrollPane, disclaimer, buttons);
        stage.setScene(new Scene(root, 720, 560));
    }

        private void showSavedRecordsScreen() {
        VBox root = new VBox(14);
        root.setPadding(new Insets(28));
        root.setStyle("-fx-background-color: #f8f9fc;");

        Label heading = new Label("Saved Student Records");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField searchField = new TextField();
        searchField.setPromptText("Search by student name...");
        searchField.setPrefWidth(280);

        Button searchBtn = createStyledButton("Search", "#3b82f6");
        Button showAllBtn = createStyledButton("Show All", "#64748b");

        HBox searchBar = new HBox(10, searchField, searchBtn, showAllBtn);
        searchBar.setAlignment(Pos.CENTER_LEFT);

        TextArea recordsArea = new TextArea();
        recordsArea.setEditable(false);
        recordsArea.setWrapText(true);
        recordsArea.setPrefHeight(340);
        recordsArea.setStyle("-fx-font-family: 'Consolas', monospace; -fx-font-size: 12px;");

        fileService.loadRecords();
        displayRecordsInArea(fileService.getAllRecords(), recordsArea);

        searchBtn.setOnAction(e -> {
            String query = searchField.getText();
            if (query == null || query.trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Empty Search", "Please type a student name to search.");
                return;
            }
            ArrayList<String> matches = fileService.searchByName(query);
            displayRecordsInArea(matches, recordsArea);
        });

        showAllBtn.setOnAction(e -> {
            searchField.clear();
            displayRecordsInArea(fileService.getAllRecords(), recordsArea);
        });

        Button backBtn = createStyledButton("Back to Home", "#475569");
        backBtn.setOnAction(e -> showWelcomeScreen());

        HBox footer = new HBox(backBtn);
        footer.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(heading, searchBar, recordsArea, footer);
        stage.setScene(new Scene(root, 720, 540));
    }

        private void displayRecordsInArea(ArrayList<String> records, TextArea area) {
        if (records.isEmpty()) {
            area.setText("No matching student records found.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String line : records) {
            sb.append(FileService.formatRecordForDisplay(line)).append("\n");
        }
        area.setText(sb.toString());
    }

    private void resetAssessment() {
        nameField.clear();
        ageField.clear();
        educationBox.setValue("Undergraduate (BS)");
        degreeField.clear();
        for (CheckBox cb : interestCheckBoxes) {
            cb.setSelected(false);
        }
        for (CheckBox cb : skillCheckBoxes) {
            cb.setSelected(false);
        }
        currentStudent = null;
    }

    private Button createStyledButton(String text, String colorHex) {
        Button btn = new Button(text);
        btn.setStyle(
            "-fx-background-color: " + colorHex + "; "
            + "-fx-text-fill: white; "
            + "-fx-font-weight: bold; "
            + "-fx-padding: 8 16 8 16; "
            + "-fx-background-radius: 5;"
        );
        return btn;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
