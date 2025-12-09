package org.example;

import java.util.List;

public interface Airport {
    void addTarif(Tarif tarif);
    Tarif getMaxDestination(List<Tarif> tarifList);

}
