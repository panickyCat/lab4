package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Comparator;
import java.util.List;

public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Cassa cassa = new Cassa();
        AirportImpl airport = new AirportImpl(cassa);  // ВАЖНО: AirportImpl (чтобы использовать save/load)

        FileReadWrite loader = new FileReadWrite();
        List<Tarif> Save = loader.loadFromFile(
                "D:\\aip\\2sem\\4laba\\WindowRenderer\\src\\main\\java\\org\\example\\data.txt",
                cassa.getTarifList());
        cassa.setTarifList(Save);

        Text title = new Text("WELCOME TO THE AIRPORT MENU");

        Button btnAddTariff = new Button("Add a tariff");
        Button btnMaxTariff = new Button("Most expensive tariff");
        Button btnShowAll = new Button("Show all tariffs");
        Button btnEdit = new Button("Edit a tariff");
        Button btnDelete = new Button("Delete a tariff");
        Button btnSave = new Button("Save to TXT");
        Button btnLoad = new Button("Load from TXT");
        Button btnExit = new Button("Exit");


        btnAddTariff.setOnAction(e -> new AddTarifWindow(airport));

        btnEdit.setOnAction(e -> {
            if (cassa.getTarifList().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "No tariffs to edit.").showAndWait();
                return;
            }
            ChoiceDialog<Tarif> dialog =
                    new ChoiceDialog<>(cassa.getTarifList().get(0), cassa.getTarifList());
            dialog.setTitle("Edit Tariff");
            dialog.setHeaderText("Choose a tariff to edit");
            dialog.showAndWait().ifPresent(selected ->
                    new AddTarifWindow(airport, selected));
        });

        btnDelete.setOnAction(e -> {
            if (cassa.getTarifList().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Nothing to delete.").showAndWait();
                return;
            }
            ChoiceDialog<Tarif> dialog =
                    new ChoiceDialog<>(cassa.getTarifList().get(0), cassa.getTarifList());
            dialog.setTitle("Delete Tariff");
            dialog.setHeaderText("Select a tariff to delete");
            dialog.showAndWait().ifPresent(selected -> {
                cassa.getTarifList().remove(selected);
                new Alert(Alert.AlertType.INFORMATION, "Deleted successfully!").showAndWait();
            });
        });

        btnMaxTariff.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Most Expensive Tariff");
            alert.setHeaderText(null);
            if (!cassa.getTarifList().isEmpty()) {
                alert.setContentText("Most expensive tariff: " +
                        airport.getMaxDestination(cassa.getTarifList()));
            } else {
                alert.setContentText("No tariffs available.");
            }
            alert.showAndWait();
        });

        btnShowAll.setOnAction(e -> {
            VBox tarifListVBox = new VBox(10);
            tarifListVBox.setPadding(new Insets(10));
            tarifListVBox.setAlignment(Pos.TOP_CENTER);

            List<Tarif> list = cassa.getTarifList();
            if (!list.isEmpty()) {
                list.sort(Comparator.comparingDouble(Tarif::getPrice));
                for (Tarif t : list) {
                    Label lblDestination = new Label("Destination: " + t.getDestination());
                    Label lblPrice = new Label("Price: $" + t.getPrice());
                    lblDestination.getStyleClass().add("label");
                    lblPrice.getStyleClass().add("label");

                    VBox card = new VBox(5, lblDestination, lblPrice);
                    card.getStyleClass().add("tarif-card");
                    tarifListVBox.getChildren().add(card);
                }
            } else {
                Label noTariffs = new Label("No tariffs available.");
                noTariffs.getStyleClass().add("label"); // тоже чёрный
                tarifListVBox.getChildren().add(noTariffs);
            }

            Stage showStage = new Stage();
            Scene scene = new Scene(new ScrollPane(tarifListVBox), 400, 400);
            scene.getStylesheets().add(getClass().getResource("/org/example/style.css").toExternalForm());
            showStage.setScene(scene);
            showStage.setTitle("All Tariffs");
            showStage.show();
        });

        btnSave.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Save Tariffs to TXT");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
            File file = chooser.showSaveDialog(stage);

            if (file != null) {
                try {
                    airport.saveToFile(file);
                    new Alert(Alert.AlertType.INFORMATION, "Saved successfully!").showAndWait();
                } catch (Exception ex) {
                    new Alert(Alert.AlertType.ERROR, "Error saving file!").showAndWait();
                }
            }
        });

        btnLoad.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Load Tariffs from TXT");
            chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
            File file = chooser.showOpenDialog(stage);

            if (file != null) {
                try {
                    airport.loadFromFile(file);
                    new Alert(Alert.AlertType.INFORMATION, "Loaded successfully!").showAndWait();
                } catch (Exception ex) {
                    new Alert(Alert.AlertType.ERROR, "Error loading file!").showAndWait();
                }
            }
        });


        btnExit.setOnAction(e -> stage.close());

        VBox root = new VBox(
                20,
                title,
                btnAddTariff,
                btnMaxTariff,
                btnShowAll,
                btnEdit,
                btnDelete,
                btnSave,
                btnLoad,
                btnExit
        );

        root.setAlignment(Pos.CENTER);
        title.getStyleClass().add("title-text");

        Scene scene = new Scene(root, 900, 600);
        scene.getStylesheets().add(getClass().getResource("/org/example/style.css").toExternalForm());

        stage.setTitle("Airport's Modern Menu");
        stage.setScene(scene);
        stage.show();
    }
}
