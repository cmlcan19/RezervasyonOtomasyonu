package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class RezervasyonController {

    // FXML annotation ile GUI'deki bileşenleri tanımlayın
    @FXML
    private RadioButton konferansRadioButton;

    @FXML
    private RadioButton sinemaRadioButton;

    @FXML
    private TextField kisiSayisiField;

    @FXML
    private Label salonTuruLabel;

    // Buton tıklama olayı için metod
    @FXML
    protected void onButtonClick(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();

        if (clickedButton.getStyle().contains("-fx-background-color: red;")) {
            // Eğer butonun rengi kırmızı ise, rengini temizle ve "Müsait" yazısı ekle
            clickedButton.setStyle("-fx-background-color: lightgreen;");
            clickedButton.setText("Müsait");
        } else {
            // Kullanıcıdan isim soyisim almak için dialog penceresi oluştur
            Dialog<String> dialog = new Dialog<>();
            dialog.setTitle("İsim ve Soyisim Girişi");

            GridPane grid = new GridPane();
            grid.setPadding(new Insets(20));
            grid.setVgap(10);
            grid.setHgap(10);

            TextField firstNameField = new TextField();
            TextField lastNameField = new TextField();

            grid.add(new Label("İsim:"), 0, 0);
            grid.add(firstNameField, 1, 0);
            grid.add(new Label("Soyisim:"), 0, 1);
            grid.add(lastNameField, 1, 1);

            dialog.getDialogPane().setContent(grid);

            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            dialog.setResultConverter(button -> {
                if (button == ButtonType.OK) {
                    String firstName = firstNameField.getText();
                    String lastName = lastNameField.getText();

                    if (firstName.isEmpty() || lastName.isEmpty()) {
                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Uyarı");
                        alert.setHeaderText(null);
                        alert.setContentText("Lütfen isim ve soyisim giriniz!");
                        alert.showAndWait();
                        return null;
                    } else {
                        String fullName = firstName + " " + lastName;
                        clickedButton.setText(fullName);
                        clickedButton.setStyle("-fx-background-color: red;");
                    }
                }
                return null;
            });

            dialog.showAndWait();
        }
    }

    // Çıkış butonuna tıklama
    @FXML
    protected void onCikisClick(ActionEvent event) {
        Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        stage.close();
    }

    // Onay butonuna tıklama
    @FXML
    protected void onConfirmClick(ActionEvent event) {
        int kisiSayisi = 0;

        if (!kisiSayisiField.getText().matches("\\d+")) {
            showErrorAlert("Hatalı karakter girişi yaptınız, lütfen sayı giriniz!");
            return;
        }

        kisiSayisi = Integer.parseInt(kisiSayisiField.getText());

        // Hata durumlarını kontrol eder
        if (konferansRadioButton.isSelected() && sinemaRadioButton.isSelected()) {
            showErrorAlert("Lütfen yalnızca bir salon türü seçiniz!");
        } else if (!konferansRadioButton.isSelected() && !sinemaRadioButton.isSelected()) {
            showErrorAlert("Lütfen bir salon türü seçiniz!");
        } else {
            // Seçilen salon türüne göre masaları oluşturur
            String salonAdi = konferansRadioButton.isSelected() ? "Konferans Salonu" : "Sinema Salonu";
            salonTuruLabel.setText(salonAdi);
            createTables(kisiSayisi, salonAdi, konferansRadioButton.isSelected());
        }
    }

    // Masaları oluşturan metod
    private void createTables(int kisiSayisi, String salonAdi, boolean isKonferans) {
        // Masaların bulunduğu yeni bir sahne oluştur
        Stage yeniStage = new Stage();
        AnchorPane root = new AnchorPane();
        root.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, null, null)));
        yeniStage.setTitle(salonAdi + " - Masalar");

        // Masaların sayısına göre sıralama yapar
        int columnCount = 5;
        int rowCount = (int) Math.ceil((double) kisiSayisi / columnCount);

        // Salon adını gösteren etiket oluşturur
        Label salonLabel = new Label(salonAdi);
        salonLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        salonLabel.setLayoutX(200);
        salonLabel.setLayoutY(25);
        salonLabel.setPrefWidth(200);
        salonLabel.setAlignment(Pos.CENTER);
        root.getChildren().add(salonLabel);

        // Konferans salonu ise sahne etiketi oluşturur
        if (isKonferans) {
            Label sahneLabel = new Label("SAHNE");
            sahneLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: red;");
            sahneLabel.setLayoutX(220);
            sahneLabel.setLayoutY(50);
            sahneLabel.setPrefWidth(150);
            sahneLabel.setAlignment(Pos.CENTER);
            root.getChildren().add(sahneLabel);
        }

        // Masaları oluşturur
        int rowPos = 0;
        int colPos = 0;
        for (int i = 0; i < kisiSayisi; i++) {
            Button newButton = new Button("Müsait");
            newButton.setPrefWidth(80);
            newButton.setLayoutX(50 + colPos * 100);
            newButton.setLayoutY(80 + rowPos * 50);
            newButton.setStyle("-fx-background-color: lightgreen;");

            colPos++;
            if (colPos >= columnCount) {
                colPos = 0;
                rowPos++;
            }

            root.getChildren().add(newButton);
            newButton.setOnAction(this::onButtonClick);
        }

        // Çıkış butonu oluştur
        Button exitButton = new Button("Çıkış");
        exitButton.setPrefWidth(80);
        exitButton.setLayoutX(500);
        exitButton.setLayoutY(rowCount * 50 + 100);
        exitButton.setOnAction(event -> {
            yeniStage.close();
        });
        root.getChildren().add(exitButton);

        // Sahneyi göster
        yeniStage.setScene(new Scene(root, 600, rowCount * 50 + 150));
        yeniStage.show();
    }

    // Hata mesajı gösteren metod
    private void showErrorAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Hata");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
