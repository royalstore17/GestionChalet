package com.example.gestionchalet.dao;

import com.example.gestionchalet.model.*;

import java.sql.*;
import java.util.*;

/**
 * Classe qui va nous permettre de faire le lien entre notre application et notre base de donnee oracle
 * c'est dans cette classe que seront ecrites toutes les requetes qui indexent notre DataBase
 */
public class ChaletDAO {
    /**
     * Récupère la liste de tous les chalets depuis la base de données.
     *
     * @return une liste d’objets {@code Chalet} représentant tous les chalets récupérés depuis la base de données
     */

    public List<Chalet> getTousLesChalets(){
        List<Chalet> listeChalets = new ArrayList<>();
        String requete = "SELECT * FROM Chalet";

        try (Connection conn = ConnexionDB.getConnexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(requete)) {

            while (rs.next()) {
                Chalet c = new Chalet(
                        rs.getString("Nom"),
                        rs.getString("Adresse"),
                        rs.getInt("prix"),
                        rs.getInt("capacite")
                );
                listeChalets.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listeChalets;
    }
}
