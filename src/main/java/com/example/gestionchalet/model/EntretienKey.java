package com.example.gestionchalet.model;

import java.util.*;

/**
 * La classe EntretienKey représente un identifiant unique pour une réservation,
 * composé d’un identifiant d'employe et d’un identifiant chalet. Elle sert de clé composite
 * permettant de distinguer les assignation entre employe et chalet dans le système.
 *
 * Cette classe fournit des méthodes pour récupérer l’identifiant du client et celui du chalet,
 * et redéfinit les méthodes equals et hashCode afin d’assurer un bon fonctionnement
 * lors de son utilisation dans des collections ou lors de comparaisons avec d’autres objets ReservationKey.
 */

public class EntretienKey {
    private final int idEmploye;
    private final int idChalet;

    /**
     * Construit une clé de réservation (EntretienKey) avec l’identifiant spécifié du client et du chalet.
     *
     * @param idEmploye l’identifiant unique de l'employe
     * @param idChalet l’identifiant unique du chalet
     */
    public EntretienKey(int idEmploye, int idChalet) {
        this.idEmploye = idEmploye;
        this.idChalet = idChalet;
    }

    public int getIdClient() { return idEmploye; }
    public int getIdChalet() { return idChalet; }

    /**
     * Détermine si l’objet spécifié est égal à l’instance actuelle.
     * Deux objets EntretienKey sont considérés comme égaux si leurs identifiants de client et de chalet sont identiques.
     *
     * @param o l’objet à comparer avec l’instance actuelle
     * @return true si l’objet spécifié est égal à l’instance actuelle ; false sinon
     */
    public boolean equals(Object o) {
        if (this == o) return true;
        if ( !(o instanceof EntretienKey) ) return false;
        EntretienKey that = (EntretienKey) o;
        return idEmploye == that.idEmploye && idChalet == that.idChalet;
    }

    /**
     * Calcule le code de hachage pour cet objet ReservationKey en se basant sur l’identifiant du client
     * et l’identifiant du chalet. Ce code de hachage est conçu pour permettre le bon fonctionnement
     * des collections basées sur le hachage telles que HashMap et HashSet.
     *
     * @return la valeur du code de hachage pour cet objet ReservationKey
     */
    public int hashCode() {
        return Objects.hash(idEmploye, idChalet);
    }
}
