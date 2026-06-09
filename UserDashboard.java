package blooddonorfinderapp;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class UserDashboard {

    private DonorManager manager = new DonorManager();

    public void start(Stage stage) {

        FileStorage.loadDonors(manager);

        Label title =
                new Label("🩸 User Dashboard");

        title.setId("titleLabel");

        ComboBox<String> bloodBox =
                new ComboBox<>();

        bloodBox.getItems().addAll(
                "A+","A-","B+","B-",
                "O+","O-","AB+","AB-"
        );

        bloodBox.setPromptText(
                "Blood Group");

        TextField cityField =
                new TextField();

        cityField.setPromptText("City");

        Button searchBtn =
                new Button("Search");

        Button showAllBtn =
                new Button("Show All");

        Button logoutBtn =
                new Button("Logout");

        HBox searchBox =
                new HBox(10);

        searchBox.getChildren().addAll(
                bloodBox,
                cityField,
                searchBtn,
                showAllBtn,
                logoutBtn
        );

        TableView<Donor> table =
                new TableView<>();

        TableColumn<Donor,String> nameCol =
                new TableColumn<>("Name");

        nameCol.setCellValueFactory(
                d -> new SimpleStringProperty(
                        d.getValue().getName()));

        TableColumn<Donor,String> bloodCol =
                new TableColumn<>("Blood");

        bloodCol.setCellValueFactory(
                d -> new SimpleStringProperty(
                        d.getValue().getBloodGroup()));

        TableColumn<Donor,String> phoneCol =
                new TableColumn<>("Phone");

        phoneCol.setCellValueFactory(
                d -> new SimpleStringProperty(
                        d.getValue().getPhone()));

        TableColumn<Donor,String> cityCol =
                new TableColumn<>("City");

        cityCol.setCellValueFactory(
                d -> new SimpleStringProperty(
                        d.getValue().getCity()));

        table.getColumns().addAll(
                nameCol,
                bloodCol,
                phoneCol,
                cityCol
        );

        table.setItems(manager.getDonors());

        searchBtn.setOnAction(e -> {

            table.setItems(
                    manager.searchDonors(
                            bloodBox.getValue(),
                            cityField.getText()
                    )
            );
        });

        showAllBtn.setOnAction(e -> {
            table.setItems(manager.getDonors());
        });

        logoutBtn.setOnAction(e -> {
            stage.close();
        });

        VBox root =
                new VBox(15);

        root.setPadding(
                new Insets(20));

        root.getChildren().addAll(
                title,
                searchBox,
                table
        );

        Scene scene =
                new Scene(root,900,600);

        scene.getStylesheets().add(
                getClass()
                        .getResource("style.css")
                        .toExternalForm()
        );

        stage.setTitle(
                "User Dashboard");

        stage.setScene(scene);
        stage.show();
    }
}
