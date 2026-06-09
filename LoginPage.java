package blooddonorfinderapp;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginPage {


public void start(Stage stage) {

    Label title =
            new Label("🩸 Blood Donor Finder");

    title.setId("titleLabel");

    Label subtitle =
            new Label("Login System");

    subtitle.setId("sectionLabel");

    TextField usernameField =
            new TextField();

    usernameField.setPromptText(
            "Username");

    PasswordField passwordField =
            new PasswordField();

    passwordField.setPromptText(
            "Password");

    Button loginBtn =
            new Button("Login");

    VBox root =
            new VBox(15);

    root.setPadding(
            new Insets(30));

    root.getChildren().addAll(
            title,
            subtitle,
            usernameField,
            passwordField,
            loginBtn
    );

    loginBtn.setOnAction(e -> {

        String username =
                usernameField.getText();

        String password =
                passwordField.getText();

        try {

            if(username.equals("admin")
                    &&
                    password.equals("1234")) {

                AdminDashboard admin =
                        new AdminDashboard();

                Stage adminStage =
                        new Stage();

                admin.start(adminStage);

                stage.close();
            }

            else if(username.equals("user")
                    &&
                    password.equals("1234")) {

                UserDashboard user =
                        new UserDashboard();

                Stage userStage =
                        new Stage();

                user.start(userStage);

                stage.close();
            }

            else {

                Alert alert =
                        new Alert(
                                Alert.AlertType.ERROR
                        );

                alert.setContentText(
                        "Invalid Username or Password"
                );

                alert.showAndWait();
            }

        } catch(Exception ex) {

            ex.printStackTrace();
        }
    });

    Scene scene =
            new Scene(root, 450, 320);

    scene.getStylesheets().add(
            getClass()
                    .getResource("style.css")
                    .toExternalForm()
    );

    stage.setTitle(
            "Login Page");

    stage.setScene(scene);

    stage.show();
}

}
