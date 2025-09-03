package com.example.rentcar;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;

public class MainApp extends Application {

    private final String url = "jdbc:mysql://mysql:3306/rentcardb?useSSL=false&allowPublicKeyRetrieval=true";
    private final String user = "root";
    private final String password = "example";

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("RentCar - Demo");

        Label lbl = new Label("RentCar Demo App (JavaFX)");
        TextArea log = new TextArea();
        log.setEditable(false);
        log.setPrefRowCount(10);

        Button btnTest = new Button("Test DB Connection & Create Sample");
        btnTest.setOnAction(e -> {
            try (Connection conn = DriverManager.getConnection(url, user, password)) {
                log.appendText("Connected to DB: " + conn.getCatalog() + "\n");
                String insert = "INSERT INTO customers(dni,name,model,marca,feNacimiento,tiene_tc) VALUES (?, ?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insert)) {
                    ps.setString(1, "12345");
                    ps.setString(2, "Walther Gaibor");
                    ps.setString(3, "Sedan");
                    ps.setString(4, "Hyundai");
                    ps.setDate(5, java.sql.Date.valueOf("1978-01-01"));
                    ps.setBoolean(6, true);
                    ps.executeUpdate();
                    log.appendText("Inserted sample customer.\n");
                } catch (SQLIntegrityConstraintViolationException ex) {
                    log.appendText("Sample already exists or constraint violated.\n");
                }
            } catch (SQLException ex) {
                log.appendText("DB error: " + ex.getMessage() + "\n");
            }
        });

        VBox root = new VBox(10, lbl, btnTest, log);
        root.setPadding(new Insets(15));
        Scene scene = new Scene(root, 600, 350);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
