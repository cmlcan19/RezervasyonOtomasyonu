package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class Controller {

    @FXML
    private Button cancelButton;

    @FXML
    private Label loginMessageLabel;

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordPasswordField;

    // Bu metot, giriş butonuna tıklandığında çalışır.
    @FXML
    protected void loginButtonOnAction(ActionEvent event) {
        String username = usernameTextField.getText();
        String password = passwordPasswordField.getText();

        // Kullanıcı adı ve şifre kontrolü
        if (username.equals("can") && password.equals("1234")) {
            loginMessageLabel.setText("Giriş Başarılı");
            openReservationView(); // Rezervasyon ekranını aç
        } else {
            loginMessageLabel.setText("Hatalı Kullanıcı Adı veya Şifre Girdiniz");
        }
    }

    // Bu metot, iptal butonuna tıklandığında çalışır.
    @FXML
    protected void cancelButtonOnAction(ActionEvent event) {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close(); // Pencereyi kapat
    }

    // Rezervasyon ekranını açan metot
    private void openReservationView() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("rezervasyon-view.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show(); // Yeni pencerede rezervasyon ekranını göster
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
