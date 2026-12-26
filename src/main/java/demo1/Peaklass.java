package com.example.demo1;

// Peaklass käivitab JavaFX mängu.

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;

public class Peaklass extends Application {

    // Loob mänguakna ja kogu kasutajaliidese.
    @Override
    public void start(Stage peaLava) {

        // Mängu tutvustus ja juhised kasutajale.
        Alert tutvustus = new Alert(Alert.AlertType.INFORMATION);

        tutvustus.setTitle("Monty Hall");
        tutvustus.setHeaderText("Tere tulemast!");

        tutvustus.setContentText(
                "Vali üks kolmest uksest.\n" +
                        "Ühe taga on auto 🚗 ja kahe taga kits 🐐.\n\n" +

                        "Pärast valikut avatakse üks kits.\n" +
                        "Siis saad valida kas vahetad ust või jääd samaks.\n\n" +

                        "Kõik mängud salvestatakse faili statistika.txt.\n\n" +

                        "KLAVIATUURI JUHTIMINE:\n" +
                        "1 = vali uks 1\n" +
                        "2 = vali uks 2\n" +
                        "3 = vali uks 3\n" +
                        "V = vaheta ust\n" +
                        "J = jää samaks\n" +
                        "N = uus mäng\n" +
                        "L = lõpeta"
        );

        tutvustus.showAndWait();

        // Muutujad mängija statistika hoidmiseks.
        int[] mangud = {0};
        int[] voitVahetades = {0};
        int[] voitPaigale = {0};
        int[] vahetasKokku = {0};
        int[] paigaleKokku = {0};

        Label pealkiri =
                new Label("Monty Hall mäng");

        Label info =
                new Label("Vali üks uks.");

        // Kolm mänguust.
        Button uks1 =
                new Button("🚪");

        Button uks2 =
                new Button("🚪");

        Button uks3 =
                new Button("🚪");

        HBox uksed =
                new HBox(20);

        uksed.getChildren()
                .addAll(uks1, uks2, uks3);

        // Mängu juhtimise nupud.
        Button vahetaNupp =
                new Button("Vaheta ust");

        Button jaaNupp =
                new Button("Jää samaks");

        Button uusMangNupp =
                new Button("Uus mäng");

        Button statistikaVordlusNupp =
                new Button("Statistika võrdlus");

        Button lopetaNupp =
                new Button("Lõpeta");

        vahetaNupp.setDisable(true);
        jaaNupp.setDisable(true);
        uusMangNupp.setDisable(true);

        HBox valikud =
                new HBox(20);

        valikud.getChildren().addAll(
                vahetaNupp,
                jaaNupp,
                uusMangNupp,
                statistikaVordlusNupp,
                lopetaNupp
        );

        // Peamine mängu vaade.
        VBox juur =
                new VBox(20);

        juur.setPadding(
                new Insets(20)
        );

        juur.setStyle(
                "-fx-alignment: center;" +
                        "-fx-background-color: linear-gradient(to bottom, #1e1e1e, #2c3e50);"
        );

        uksed.setStyle("-fx-alignment: center;");
        valikud.setStyle("-fx-alignment: center;");

        pealkiri.setStyle(
                "-fx-font-size: 30px;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;"
        );

        info.setStyle(
                "-fx-font-size: 18px;" +
                        "-fx-text-fill: white;"
        );

        uks1.setStyle(
                "-fx-font-size: 50px;" +
                        "-fx-background-radius: 20px;"
        );

        uks2.setStyle(
                "-fx-font-size: 50px;" +
                        "-fx-background-radius: 20px;"
        );

        uks3.setStyle(
                "-fx-font-size: 50px;" +
                        "-fx-background-radius: 20px;"
        );

        vahetaNupp.setStyle("-fx-font-size: 16px;");
        jaaNupp.setStyle("-fx-font-size: 16px;");
        uusMangNupp.setStyle("-fx-font-size: 16px;");
        statistikaVordlusNupp.setStyle("-fx-font-size: 16px;");
        lopetaNupp.setStyle("-fx-font-size: 16px;");

        juur.getChildren().addAll(
                pealkiri,
                info,
                uksed,
                valikud
        );

        Scene stseen =
                new Scene(juur, 1000, 700);

        // Seob nuppude suurused akna suurusega.
        uks1.prefWidthProperty().bind(
                stseen.widthProperty().divide(6)
        );

        uks2.prefWidthProperty().bind(
                stseen.widthProperty().divide(6)
        );

        uks3.prefWidthProperty().bind(
                stseen.widthProperty().divide(6)
        );

        uks1.prefHeightProperty().bind(
                stseen.heightProperty().divide(2.3)
        );

        uks2.prefHeightProperty().bind(
                stseen.heightProperty().divide(2.3)
        );

        uks3.prefHeightProperty().bind(
                stseen.heightProperty().divide(2.3)
        );

        // Loob mängu loogika objekti.
        Mangujuht taavi =
                new Mangujuht();

        taavi.uueManguSeis();

        final int[] mangijaValik = {-1};
        final int[] avatudUks = {-1};

        Button[] ukseNupud =
                {uks1, uks2, uks3};

        // Töötleb mängija ukse valikut.
        EventHandler<ActionEvent> ukseValik = e -> {

            Button vajutatud =
                    (Button) e.getSource();

            if (vajutatud == uks1) {
                mangijaValik[0] = 0;
            }

            if (vajutatud == uks2) {
                mangijaValik[0] = 1;
            }

            if (vajutatud == uks3) {
                mangijaValik[0] = 2;
            }

            avatudUks[0] =
                    taavi.avaKits(
                            mangijaValik[0]
                    );

            ukseNupud[avatudUks[0]]
                    .setText("🐐");

            ukseNupud[avatudUks[0]]
                    .setDisable(true);

            info.setText(
                    "Kas soovid ust vahetada?"
            );

            vahetaNupp.setDisable(false);
            jaaNupp.setDisable(false);

            uks1.setDisable(true);
            uks2.setDisable(true);
            uks3.setDisable(true);

            ukseNupud[avatudUks[0]]
                    .setDisable(false);
        };

        uks1.setOnAction(ukseValik);
        uks2.setOnAction(ukseValik);
        uks3.setOnAction(ukseValik);

        // Kui mängija otsustab ust vahetada.
        vahetaNupp.setOnAction(e -> {

            int uusValik =
                    taavi.valiVahetatavUks(
                            mangijaValik[0]
                    );

            boolean voit =
                    taavi.kontrolliVoitu(
                            uusValik
                    );

            ukseNupud[uusValik]
                    .setText(
                            voit ? "🚗" : "🐐"
                    );

            info.setText(
                    voit
                            ? "🎉 Võitsid auto!"
                            : "😢 Kaotasid."
            );

            mangud[0]++;
            vahetasKokku[0]++;

            if (voit) {
                voitVahetades[0]++;
            }

            salvestaFaili(
                    "Vahetas ust - "
                            + (voit ? "VÕIT" : "KAOTUS")
            );

            vahetaNupp.setDisable(true);
            jaaNupp.setDisable(true);

            uusMangNupp.setDisable(false);
        });

        // Kui mängija jääb oma algse valiku juurde.
        jaaNupp.setOnAction(e -> {

            boolean voit =
                    taavi.kontrolliVoitu(
                            mangijaValik[0]
                    );

            ukseNupud[mangijaValik[0]]
                    .setText(
                            voit ? "🚗" : "🐐"
                    );

            info.setText(
                    voit
                            ? "🎉 Võitsid auto!"
                            : "😢 Kaotasid."
            );

            mangud[0]++;
            paigaleKokku[0]++;

            if (voit) {
                voitPaigale[0]++;
            }

            salvestaFaili(
                    "Jäi samaks - "
                            + (voit ? "VÕIT" : "KAOTUS")
            );

            vahetaNupp.setDisable(true);
            jaaNupp.setDisable(true);

            uusMangNupp.setDisable(false);
        });

        // Lähtestab mängu uue vooru jaoks.
        uusMangNupp.setOnAction(e -> {

            taavi.uueManguSeis();

            mangijaValik[0] = -1;
            avatudUks[0] = -1;

            for (Button uks : ukseNupud) {

                uks.setText("🚪");
                uks.setDisable(false);
            }

            info.setText("Vali üks uks.");

            vahetaNupp.setDisable(true);
            jaaNupp.setDisable(true);
            uusMangNupp.setDisable(true);
        });

        // Kuvab varasema ja praeguse statistika võrdluse.
        statistikaVordlusNupp.setOnAction(e -> {

            int varasemadMangud = 0;
            int varasemadVoidud = 0;

            try {

                BufferedReader reader =
                        new BufferedReader(
                                new FileReader(
                                        "statistika.txt"
                                )
                        );

                String rida;

                while ((rida = reader.readLine()) != null) {

                    varasemadMangud++;

                    if (rida.contains("VÕIT")) {
                        varasemadVoidud++;
                    }
                }

                reader.close();

            } catch (IOException ex) {

                Alert error =
                        new Alert(Alert.AlertType.ERROR);

                error.setTitle("Viga");

                error.setHeaderText(
                        "Statistika lugemine ebaõnnestus"
                );

                error.setContentText(
                        ex.getMessage()
                );

                error.showAndWait();

                return;
            }

            double varasemVoiduProtsent =
                    varasemadMangud == 0
                            ? 0
                            : (double) varasemadVoidud
                            / varasemadMangud * 100;

            int praegusedVoidud =
                    voitVahetades[0]
                            + voitPaigale[0];

            double praeguneVoiduProtsent =
                    mangud[0] == 0
                            ? 0
                            : (double) praegusedVoidud
                            / mangud[0] * 100;

            CategoryAxis xAxis =
                    new CategoryAxis();

            NumberAxis yAxis =
                    new NumberAxis();

            BarChart<String, Number> graafik =
                    new BarChart<>(xAxis, yAxis);

            graafik.setTitle(
                    "Varasema ja praeguse statistika võrdlus"
            );

            XYChart.Series<String, Number> seeria =
                    new XYChart.Series<>();

            seeria.setName("Võiduprotsent");

            seeria.getData().add(
                    new XYChart.Data<>(
                            "Varasem statistika",
                            varasemVoiduProtsent
                    )
            );

            seeria.getData().add(
                    new XYChart.Data<>(
                            "Praegune statistika",
                            praeguneVoiduProtsent
                    )
            );

            graafik.getData().add(seeria);

            VBox vaade =
                    new VBox(20);

            vaade.setPadding(
                    new Insets(20)
            );

            vaade.setStyle(
                    "-fx-alignment: center;"
            );

            Label tekst =
                    new Label(

                            "Varasemad mängud kokku: "
                                    + varasemadMangud

                                    + "\nVarasem võiduprotsent: "
                                    + String.format(
                                    "%.1f",
                                    varasemVoiduProtsent
                            ) + "%"

                                    + "\n\nPraegused mängud kokku: "
                                    + mangud[0]

                                    + "\nPraegune võiduprotsent: "
                                    + String.format(
                                    "%.1f",
                                    praeguneVoiduProtsent
                            ) + "%"
                    );

            tekst.setStyle(
                    "-fx-font-size: 18px;"
            );

            vaade.getChildren()
                    .addAll(tekst, graafik);

            Scene scene =
                    new Scene(
                            vaade,
                            800,
                            600
                    );

            Stage stage =
                    new Stage();

            stage.setTitle(
                    "Statistika võrdlus"
            );

            stage.setScene(scene);

            stage.show();
        });

        // Kuvab mängija statistika ja lõpetab programmi.
        lopetaNupp.setOnAction(e -> {

            double sinuVahetusProtsent =
                    vahetasKokku[0] == 0
                            ? 0
                            : (double) voitVahetades[0]
                            / vahetasKokku[0] * 100;

            double sinuPaigaleProtsent =
                    paigaleKokku[0] == 0
                            ? 0
                            : (double) voitPaigale[0]
                            / paigaleKokku[0] * 100;

            CategoryAxis xAxis =
                    new CategoryAxis();

            NumberAxis yAxis =
                    new NumberAxis();

            BarChart<String, Number> graafik =
                    new BarChart<>(xAxis, yAxis);

            graafik.setTitle("Sinu statistika");

            XYChart.Series<String, Number> seeria =
                    new XYChart.Series<>();

            seeria.setName("Võiduprotsent");

            seeria.getData().add(
                    new XYChart.Data<>(
                            "Sina vahetades",
                            sinuVahetusProtsent
                    )
            );

            seeria.getData().add(
                    new XYChart.Data<>(
                            "Teooria vahetades",
                            66.6
                    )
            );

            seeria.getData().add(
                    new XYChart.Data<>(
                            "Sina paigale",
                            sinuPaigaleProtsent
                    )
            );

            seeria.getData().add(
                    new XYChart.Data<>(
                            "Teooria paigale",
                            33.3
                    )
            );

            graafik.getData().add(seeria);

            VBox statistikaVaade =
                    new VBox(20);

            statistikaVaade.setStyle("-fx-alignment: center;");

            Label tekst = new Label(
                    "Mänge kokku: "
                            + mangud[0]
                            + "\n\n"

                            + "Sinu võiduprotsent vahetades: "
                            + String.format(
                            "%.1f",
                            sinuVahetusProtsent
                    )
                            + "%\n"

                            + "Teoreetiline ideaal vahetades: 66.6%\n\n"

                            + "Sinu võiduprotsent paigale jäädes: "
                            + String.format(
                            "%.1f",
                            sinuPaigaleProtsent
                    )
                            + "%\n"

                            + "Teoreetiline ideaal paigale jäädes: 33.3%"
            );

            tekst.setStyle("-fx-font-size: 18px;");

            statistikaVaade.setPadding(
                    new Insets(20)
            );

            statistikaVaade.getChildren()
                    .addAll(tekst, graafik);

            Scene statistikaScene =
                    new Scene(
                            statistikaVaade,
                            900,
                            700
                    );

            Stage statistikaStage =
                    new Stage();

            statistikaStage.setTitle(
                    "Statistika"
            );

            statistikaStage.setScene(
                    statistikaScene
            );

            statistikaStage.setOnCloseRequest(
                    event -> peaLava.close()
            );

            statistikaStage.show();

            peaLava.hide();
        });

        // Töötleb klaviatuuri vajutusi.
        stseen.setOnKeyPressed(e -> {

            if (e.getCode() == KeyCode.DIGIT1 &&
                    !uks1.isDisabled()) {

                uks1.fire();
            }

            else if (e.getCode() == KeyCode.DIGIT2 &&
                    !uks2.isDisabled()) {

                uks2.fire();
            }

            else if (e.getCode() == KeyCode.DIGIT3 &&
                    !uks3.isDisabled()) {

                uks3.fire();
            }

            else if (e.getCode() == KeyCode.V &&
                    !vahetaNupp.isDisabled()) {

                vahetaNupp.fire();
            }

            else if (e.getCode() == KeyCode.J &&
                    !jaaNupp.isDisabled()) {

                jaaNupp.fire();
            }

            else if (e.getCode() == KeyCode.N &&
                    !uusMangNupp.isDisabled()) {

                uusMangNupp.fire();
            }

            else if (e.getCode() == KeyCode.L) {

                lopetaNupp.fire();
            }
        });

        peaLava.setTitle("Monty Hall");

        peaLava.setScene(stseen);

        peaLava.show();

        // Annab klaviatuuri fookuse stseenile.
        stseen.getRoot().requestFocus();
    }

    // Salvestab mängu tulemuse faili statistika.txt.
    public void salvestaFaili(String tekst) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    "statistika.txt",
                                    true
                            )
                    );

            writer.write(
                    java.time.LocalDateTime.now()
                            + " | "
                            + tekst
            );

            writer.newLine();

            writer.close();

        } catch (IOException e) {

            Alert error =
                    new Alert(Alert.AlertType.ERROR);

            error.setTitle("Viga");

            error.setHeaderText(
                    "Faili kirjutamine ebaõnnestus"
            );

            error.setContentText(
                    e.getMessage()
            );

            error.showAndWait();
        }
    }

    // Käivitab JavaFX programmi.
    public static void main(String[] args) {
        launch(args);
    }
}