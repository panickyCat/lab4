package org.example;

import java.io.*;
import java.util.List;

public class FileReadWrite {
    public void saveToFile(String filename, List<Tarif> tarifList) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Tarif t : tarifList) {
                writer.printf("%s,%.2f\n",
                        t.getDestination().name(),
                        t.getPrice());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Tarif> loadFromFile(String filename, List<Tarif> tarifList) {
        tarifList.clear();
        File file = new File(filename);
        if (!file.exists()) return List.of();
        System.out.println("dnjndjnjfenj");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    Destination dest = Destination.valueOf(parts[0]);
                    double price = Double.parseDouble(parts[1]);
                    tarifList.add(new Tarif(dest, price));
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
        }
        return tarifList;
    }
}
