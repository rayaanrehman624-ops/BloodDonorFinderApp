package blooddonorfinderapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class AdminDashboard {

    private DonorManager manager = new DonorManager();

    public void start(Stage stage) {

        FileStorage.loadDonors(manager);

        Label title = new Label("🩸 Admin Dashboard");
        title.setId("titleLabel");

        // =========================
        // ADD DONOR SECTION
        // =========================

        Label addTitle = new Label("Add New Donor");
        addTitle.setId("sectionLabel");

        TextField nameField = new TextField();
        nameField.setPromptText("Donor Name");

        ComboBox<String> bloodBox = new ComboBox<>();
        bloodBox.getItems().addAll(
                "A+", "A-", "B+", "B-",
                "O+", "O-", "AB+", "AB-"
        );
        bloodBox.setPromptText("Blood Group");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        TextField cityField = new TextField();
        cityField.setPromptText("City");

        Button addBtn = new Button("Add Donor");

        HBox addBox = new HBox(10);
        addBox.getChildren().addAll(
                nameField,
                bloodBox,
                phoneField,
                cityField,
                addBtn
        );

        VBox addPanel = new VBox(10);
        addPanel.getStyleClass().add("card");
        addPanel.getChildren().addAll(
                addTitle,
                addBox
        );

        // =========================
        // SEARCH SECTION
        // =========================

        Label searchTitle = new Label("Search Donors");
        searchTitle.setId("sectionLabel");

        ComboBox<String> searchBlood = new ComboBox<>();
        searchBlood.getItems().addAll(
                "A+", "A-", "B+", "B-",
                "O+", "O-", "AB+", "AB-"
        );
        searchBlood.setPromptText("Blood Group");

        TextField searchCity = new TextField();
        searchCity.setPromptText("City");

        Button searchBtn = new Button("Search");
        Button showAllBtn = new Button("Show All");

        HBox searchBox = new HBox(10);
        searchBox.getChildren().addAll(
                searchBlood,
                searchCity,
                searchBtn,
                showAllBtn
        );

        VBox searchPanel = new VBox(10);
        searchPanel.getStyleClass().add("card");
        searchPanel.getChildren().addAll(
                searchTitle,
                searchBox
        );

        // =========================
        // TABLE VIEW
        // =========================

        TableView<Donor> table = new TableView<>();

        TableColumn<Donor, String> nameCol =
                new TableColumn<>("Name");

        nameCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getName()));

        TableColumn<Donor, String> bloodCol =
                new TableColumn<>("Blood Group");

        bloodCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getBloodGroup()));

        TableColumn<Donor, String> phoneCol =
                new TableColumn<>("Phone");

        phoneCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getPhone()));

        TableColumn<Donor, String> cityCol =
                new TableColumn<>("City");

        cityCol.setCellValueFactory(data ->
                new SimpleStringProperty(
                        data.getValue().getCity()));

        table.getColumns().addAll(
                nameCol,
                bloodCol,
                phoneCol,
                cityCol
        );

        table.setItems(manager.getDonors());

        table.setPrefHeight(350);

        // =========================
        // BUTTONS
        // =========================

        Button deleteBtn =
                new Button("Delete Selected");

        Button logoutBtn =
                new Button("Logout");

        HBox bottomButtons =
                new HBox(10);

        bottomButtons.getChildren().addAll(
                deleteBtn,
                logoutBtn
        );

        // =========================
        // EVENTS
        // =========================

        addBtn.setOnAction(e -> {

            if (nameField.getText().isEmpty()
                    || bloodBox.getValue() == null
                    || phoneField.getText().isEmpty()
                    || cityField.getText().isEmpty()) {

                Alert alert = new Alert(
                        Alert.AlertType.WARNING);

                alert.setHeaderText(null);
                alert.setContentText(
                        "Please fill all fields.");

                alert.showAndWait();
                return;
            }

            Donor donor = new Donor(
                    nameField.getText(),
                    bloodBox.getValue(),
                    phoneField.getText(),
                    cityField.getText()
            );

            manager.addDonor(donor);

            FileStorage.saveDonors(
                    manager.getDonors());

            table.refresh();

            nameField.clear();
            phoneField.clear();
            cityField.clear();
            bloodBox.setValue(null);
        });

        searchBtn.setOnAction(e -> {

            if (searchBlood.getValue() == null
                    || searchCity.getText().isEmpty()) {

                Alert alert = new Alert(
                        Alert.AlertType.INFORMATION);

                alert.setContentText(
                        "Select blood group and city.");

                alert.showAndWait();
                return;
            }

            table.setItems(
                    manager.searchDonors(
                            searchBlood.getValue(),
                            searchCity.getText()
                    )
            );
        });

        showAllBtn.setOnAction(e -> {
            table.setItems(manager.getDonors());
        });

        deleteBtn.setOnAction(e -> {

            Donor selected =
                    table.getSelectionModel()
                            .getSelectedItem();

            if (selected == null) {

                Alert alert = new Alert(
                        Alert.AlertType.WARNING);

                alert.setContentText(
                        "Select a donor first.");

                alert.showAndWait();
                return;
            }

            manager.getDonors().remove(selected);

            FileStorage.saveDonors(
                    manager.getDonors());

            table.refresh();
        });

        logoutBtn.setOnAction(e -> {
            stage.close();
        });

        // =========================
        // ROOT
        // =========================

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        root.getChildren().addAll(
                title,
                addPanel,
                searchPanel,
                table,
                bottomButtons
        );

        // =========================
        // SCENE
        // =========================

        Scene scene =
                new Scene(root, 1000, 650);

        java.net.URL cssURL =
                getClass().getResource("style.css");

        if (cssURL != null) {

            scene.getStylesheets().add(
                    cssURL.toExternalForm());

        } else {

            System.out.println(
                    "style.css not found!");
        }

        stage.setTitle(
                "Blood Donor Management System");

        stage.setScene(scene);
        stage.show();
    }
}