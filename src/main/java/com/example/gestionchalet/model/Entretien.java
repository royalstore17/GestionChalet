package com.example.gestionchalet.model;

import java.util.*;
public class Entretien {
    private static Map<EntretienKey, Entretien> entretiens = new HashMap<>();
    private int idEmploye;
    private int idChalet;

    public Entretien(int idEmploye, int idChalet) {
        EntretienKey key = new EntretienKey(idEmploye, idChalet);
        if (entretiens.containsKey(key)){
            throw new IllegalArgumentException("cet employe est deja assigne a l'entretien de ce chalet");
        }
        this.idEmploye = idEmploye;
        this.idChalet = idChalet;
        entretiens.put(key, this);
    }

    public static Entretien getEntretien(int idEmploye, int idChalet) {
        return entretiens.get(new EntretienKey(idEmploye, idChalet));
    }

}
