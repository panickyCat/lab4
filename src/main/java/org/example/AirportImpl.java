package org.example;

import java.io.*;
import java.util.List;

public class AirportImpl implements Airport {
    private final Cassa cassa;

    public AirportImpl(Cassa cassa){
        this.cassa = cassa;
    }

    @Override
    public void addTarif(Tarif tarif) {
        cassa.addTarif(tarif);
    }

    @Override
    public Tarif getMaxDestination(List<Tarif> tarifList) {
        double currentMax = 0;
        Tarif max = null;
        for (Tarif tarif : tarifList) {
            if (currentMax < tarif.getPrice()) {
                currentMax = tarif.getPrice();
                max = tarif;
            }
        }
        return max;
    }

    public void saveToFile(File file) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            for (Tarif t : cassa.getTarifList()) {

                writer.write(
                        t.getDestination() + ";" +
                                t.getPrice() + ";"
                );

                writer.newLine();
            }
        }
    }

    public void loadFromFile(File file) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(";");

                Destination dest = Destination.valueOf(parts[0]);
                double price = Double.parseDouble(parts[1]);
                Tarif t = new Tarif(dest, price);
                cassa.addTarif(t);
            }
        }
    }
}
