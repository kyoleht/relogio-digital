package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class RelogioDigital extends Application {

    @Override
    public void start(Stage palco) {
        Label dateLabel = new Label();
        dateLabel.setStyle("-fx-font-size: 24pt; -fx-text-fill: yellow;");

        Label timeLabel = new Label();
        timeLabel.setStyle("-fx-font-size: 24pt; -fx-text-fill: yellow;");

        // formata data
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/uuuu");
        
        // formata hora
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // não entendi essa parte muito bem, mas é para atualizar o relógio
        Runnable atualizarRelogio = () -> {
            LocalDateTime now = LocalDateTime.now();
           
            dateLabel.setText("Data: " + now.format(dateFormatter));
            timeLabel.setText("Hora: " + now.format(timeFormatter));
        };

        // atualiza em tempo real
        Timeline linhaDoTempo = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> atualizarRelogio.run())
        );
        linhaDoTempo.setCycleCount(Timeline.INDEFINITE);
        linhaDoTempo.play();

        Label title = new Label("Relógio Digital");

        VBox layout = new VBox(10, title, dateLabel, timeLabel);
        layout.setStyle("-fx-background-color: black;");
        layout.setPadding(new Insets(10));
        layout.setAlignment(Pos.CENTER);

        Scene cena = new Scene(layout, 350, 250);

        palco.setTitle("Relógio Digital");
        palco.setScene(cena);
        palco.show();
    }

    public static void main(String[] args) {
        launch();
    }

}