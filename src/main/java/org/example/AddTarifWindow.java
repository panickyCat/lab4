package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AddTarifWindow extends Stage {

    private final Airport airport;
    private final Tarif editableTarif;

//перегрузка конструктора
    // добавление тарифа
    public AddTarifWindow(Airport airport) {
        this(airport, null);
    }
//редактирование тарифа
    public AddTarifWindow(Airport airport, Tarif tarifToEdit) {
        this.airport = airport;
        this.editableTarif = tarifToEdit;

        setTitle(tarifToEdit == null ? "Add Tarif" : "Edit Tarif");

        GridPane grid = new GridPane();
        grid.setVgap(15);
        grid.setHgap(10);
        grid.setPadding(new Insets(25));
        grid.setAlignment(Pos.CENTER);

        ComboBox<Destination> destinationCombo = new ComboBox<>();
        destinationCombo.getItems().addAll(Destination.values());
        grid.add(new Label("Destination:"), 0, 0);
        grid.add(destinationCombo, 1, 0);

        TextField priceField = new TextField();
        grid.add(new Label("Price:"), 0, 1);
        grid.add(priceField, 1, 1);

        CheckBox discountCheck = new CheckBox("Has discount");
        grid.add(discountCheck, 0, 2);

        TextField discountField = new TextField();
        discountField.setDisable(true);
        grid.add(new Label("Discount (%):"), 0, 3);
        grid.add(discountField, 1, 3);

        if (editableTarif != null) {
            destinationCombo.getSelectionModel().select(editableTarif.getDestination());
            priceField.setText(String.valueOf(editableTarif.getPrice()));
        }

        discountCheck.selectedProperty().addListener((obs, oldVal, newVal) -> discountField.setDisable(!newVal));

        // Validation
        priceField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*[\\.,]?\\d*") || newVal.length() > 10) priceField.setText(oldVal);
            if (newVal.contains(",")) priceField.setText(newVal.replace(",", "."));
        });

        discountField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) discountField.setText(oldVal);
            if (!newVal.isEmpty()) {
                int val = Integer.parseInt(newVal);
                if (val < 0 || val > 100) discountField.setText(oldVal);
            }
        });

        Button saveBtn = new Button(editableTarif == null ? "Add" : "Save");
        grid.add(saveBtn, 1, 4);
        saveBtn.setDefaultButton(true);

        saveBtn.setOnAction(e -> {
            if (destinationCombo.getValue() == null) {
                new Alert(Alert.AlertType.ERROR, "Please select a destination!").showAndWait();
                return;
            }
            try {
                Destination destination = destinationCombo.getValue();
                double price = Double.parseDouble(priceField.getText());
                int discount = discountCheck.isSelected() ? Integer.parseInt(discountField.getText()) : 0;

                if (editableTarif == null) airport.addTarif(new Tarif(destination, price, discount));
                else {
                    editableTarif.setDestination(destination);
                    editableTarif.setPrice(price);
                }

                new Alert(Alert.AlertType.INFORMATION, "Saved!").showAndWait();
                close();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, "Invalid data!").showAndWait();
            }
        });

        Scene scene = new Scene(grid, 450, 350);
        scene.getStylesheets().add(getClass().getResource("/org/example/style.css").toExternalForm());


        grid.getStyleClass().add("add-tarif-root");

        setScene(scene);
        show();
    }
}
