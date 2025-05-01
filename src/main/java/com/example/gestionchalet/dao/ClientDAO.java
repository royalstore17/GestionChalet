package com.example.gestionchalet.dao;

import com.example.gestionchalet.model.Client;
import java.sql.*;
import java.util.*;

/**
 * Classe qui va nous permettre de faire le lien entre notre application et notre base de donnee oracle
 * c'est dans cette classe que seront ecrites toutes les requetes qui indexent notre DataBase
 */
public class ClientDAO {

    /**
     * Retrieves a list of all clients from the database.
     *
     * @return a list of Client objects representing all clients stored in the database.
     * @throws RuntimeException if any database access error occurs.
     */
    public List<Client> getTousLesClients(){
        List<Client> listeClients = new ArrayList<>();
        String requete = "SELECT * FROM Client";

        try ( Connection connect = ConnexionDB.getConnexion();
              Statement stmt = connect.createStatement();
              ResultSet rs = stmt.executeQuery(requete)) {
            while (rs.next()) {
                Client c = new Client(
                        rs.getString("Nom"),
                        rs.getString("Prenom"),
                        rs.getInt("Numero de telephone"),
                        rs.getString("Adresse")
                );
                listeClients.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listeClients;
    }
}
