package ie.atu.ComputerManager;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.List;

public class Main extends Application {

    // Create an instance of the ComputerManager
    ComputerManager cm = new ComputerManager();

    // ObservableList and TableView for dynamic updates
    private ObservableList<Computer> computerList = FXCollections.observableArrayList();
    private TableView<Computer> tableView = new TableView<>();

    // Helper method for showing alerts
    private void showAlert(String title, String content, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    // Setup TableView
    private void setupTableView() {
        TableColumn<Computer, String> macColumn = new TableColumn<>("MAC Address");
        macColumn.setCellValueFactory(new PropertyValueFactory<>("MacAddress"));
        macColumn.setPrefWidth(300);

        TableColumn<Computer, Integer> ageColumn = new TableColumn<>("Age");
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));

        TableColumn<Computer, Boolean> workingColumn = new TableColumn<>("Working");
        workingColumn.setCellValueFactory(new PropertyValueFactory<>("isWorking"));

        tableView.getColumns().addAll(macColumn, ageColumn, workingColumn);
    }

    @Override
    public void start(Stage primaryStage) {
        // Create a GridPane to arrange the elements
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        
        // Create a text node for the label at the top of the scene
        Text txtHeader = new Text("Computer Manager");
        txtHeader.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        txtHeader.setFill(Color.DARKBLUE);

        Button btnAddComputer = new Button("Add Computer");
        Button btnDeleteComputer = new Button("Delete Computer");
        Button btnSaveComputers = new Button("Save Computers");
        Button btnLoadComputers = new Button("Load Computers");
        Button btnShowTotal = new Button("Show Total Computers");

        TextArea taMyOutput = new TextArea();
        taMyOutput.setPrefHeight(100);
        taMyOutput.setEditable(false);

        // TextFields for adding or deleting a computer
        TextField txtMacAddress = new TextField();
        txtMacAddress.setPromptText("Enter MAC Address");
        TextField txtAge = new TextField();
        txtAge.setPromptText("Enter Age");
        CheckBox chkIsWorking = new CheckBox("Is Working");

        // Filter TextField
        TextField filterField = new TextField();
        filterField.setPromptText("Filter by MAC Address");
        filterField.textProperty().addListener((observable, oldValue, newValue) -> {
            List<Computer> filteredList = cm.searchComputerByMacAddress(newValue)
                    .map(List::of)
                    .orElse(cm.getSortedComputersByAge());
            computerList.setAll(filteredList);
        });

        // Setup TableView
        setupTableView();
        tableView.setItems(computerList);

        // Button actions
        btnShowTotal.setOnAction(e -> {
            taMyOutput.setText("Current total of Computers: " + cm.findTotalNumberOfComputers());
        });

        btnAddComputer.setOnAction(e -> {
            try {
                String macAddress = txtMacAddress.getText();
                int age = Integer.parseInt(txtAge.getText());
                boolean isWorking = chkIsWorking.isSelected();

                cm.addComputer(macAddress, age, isWorking);
                computerList.setAll(cm.getSortedComputersByAge());
                showAlert("Success", "Computer added successfully!", Alert.AlertType.INFORMATION);
            } catch (NumberFormatException ex) {
                showAlert("Error", "Invalid input for Age.", Alert.AlertType.ERROR);
            }
        });

        btnDeleteComputer.setOnAction(e -> {
            String macAddressToDelete = txtMacAddress.getText();
            if (cm.deleteComputer(macAddressToDelete)) {
                computerList.setAll(cm.getSortedComputersByAge());
                showAlert("Success", "Computer deleted successfully!", Alert.AlertType.INFORMATION);
            } else {
                showAlert("Error", "Computer not found.", Alert.AlertType.ERROR);
            }
        });

        btnSaveComputers.setOnAction(e -> {
            cm.saveComputers("computers.dat");
            showAlert("Success", "Computers saved to file.", Alert.AlertType.INFORMATION);
        });

        btnLoadComputers.setOnAction(e -> {
            cm.loadComputers("computers.dat");
            computerList.setAll(cm.getSortedComputersByAge());
            showAlert("Success", "Computers loaded from file.", Alert.AlertType.INFORMATION);
        });

        // Adding components to the grid
        gridPane.add(txtHeader, 0, 0, 2, 1);
        gridPane.add(btnShowTotal, 0, 1);
        gridPane.add(btnAddComputer, 0, 2);
        gridPane.add(btnDeleteComputer, 0, 3);
        gridPane.add(btnSaveComputers, 0, 4);
        gridPane.add(btnLoadComputers, 0, 5);

        // Adding input fields for adding and deleting computers
        gridPane.add(new Label("MAC Address:"), 1, 2);
        gridPane.add(txtMacAddress, 2, 2);
        gridPane.add(new Label("Age:"), 1, 3);
        gridPane.add(txtAge, 2, 3);
        gridPane.add(chkIsWorking, 2, 4);

        // Adding Filter Field
        gridPane.add(new Label("Filter:"), 1, 5);
        gridPane.add(filterField, 2, 5);

        // Adding TableView and Output Area
        gridPane.add(tableView, 0, 6, 3, 1);
        gridPane.add(taMyOutput, 0, 7, 3, 1);

        // Create scene and set it on the stage
        Scene scene = new Scene(gridPane, 800, 600);

        // Adding the CSS 
        scene.getStylesheets().add(getClass().getResource("/resources/style.css").toExternalForm());

        primaryStage.setTitle("Computer Manager Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Launch the JavaFX application
        launch(args);
    }
}
