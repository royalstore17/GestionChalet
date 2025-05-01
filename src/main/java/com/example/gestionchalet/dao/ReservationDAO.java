package com.example.gestionchalet.dao;

import com.example.gestionchalet.model.Reservation;
import java.sql.*;
import java.util.*;

/**
 * Classe qui va nous permettre de faire le lien entre notre application et notre base de donnee oracle
 * c'est dans cette classe que seront ecrites toutes les requetes qui indexent notre DataBase
 */
public class ReservationDAO {

    /**
     * Récupère toutes les réservations depuis la base de données.
     *
     * @return une liste d’objets {@code Reservation} contenant les détails des réservations.
     *         Si aucune réservation n’est trouvée, une liste vide est retournée.
     * @throws RuntimeException si une erreur liée à SQL survient lors du processus de récupération.
     */

    public List<Reservation> getToutesLesReservations(){
        List<Reservation> listeReservations = new ArrayList<>();
        String requete = "SELECT * FROM Reservation";

        try ( Connection connect = ConnexionDB.getConnexion();
              Statement stmt = connect.createStatement();
              ResultSet rs = stmt.executeQuery(requete);
        ) {
            while (rs.next()) {
                Reservation r = new Reservation(
                        rs.getInt("id du client"),
                        rs.getInt("id du Chalet"),
                        rs.getInt("Nombre de personne"),
                        rs.getDate("Date debut").toLocalDate(),
                        rs.getDate("Date fin").toLocalDate()
                );
                listeReservations.add(r);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listeReservations;
    }
}
