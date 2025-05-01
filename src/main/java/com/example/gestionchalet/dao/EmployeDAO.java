package com.example.gestionchalet.dao;

import com.example.gestionchalet.model.Client;
import com.example.gestionchalet.model.Employe;

import java.sql.*;
import java.util.*;

/**
 * Classe qui va nous permettre de faire le lien entre notre application et notre base de donnee oracle
 * c'est dans cette classe que seront ecrites toutes les requetes qui indexent notre DataBase
 */
public class EmployeDAO {

    /**
     * Methode qui execute une requette sql et retourne la liste de client
     * @return une liste d'objet Clients
     */
    public List<Employe> getTousLesEmployes(){
        List<Employe> listeEmploye = new ArrayList<>();
        String requete = "SELECT * FROM Employe";

        try ( Connection connect = ConnexionDB.getConnexion();
              Statement stmt = connect.createStatement();
              ResultSet rs = stmt.executeQuery(requete)) {
            while (rs.next()) {
                Employe c = new Employe(
                        rs.getString("Nom"),
                        rs.getString("Prenom"),
                        rs.getInt("Numero de telephone"),
                        rs.getString("Adresse")
                );
                listeEmploye.add(c);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listeEmploye;
    }
}
