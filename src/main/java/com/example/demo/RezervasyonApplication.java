package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;


public class RezervasyonApplication extends Application {
    public void init() throws Exception{
        System.out.println("init fonks. başlatıldı");
        super.init();
    }

    @Override
    public void     start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(RezervasyonApplication.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 640, 442);
        stage.setScene(scene);
        stage.show();
    }
    public void stop() throws Exception{
        System.out.println("Stop çalıştırıldı");
        super.stop();
    }
    public static void main(String[] args) {
        launch();
    }
}