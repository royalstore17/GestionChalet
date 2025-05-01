package com.example.gestionchalet.model;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Reservation {
    public static Map<ReservationKey, Reservation> reservationsMap = new HashMap<>();
    private static int id=0;
    private int idClient;
    private int idChalet;
    private int nbPersonnes;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Status statu;

    public Reservation( int idClient, int idChalet, int nbPersonnes, LocalDate dateDebut, LocalDate dateFin ) {
        if ( dateFin.isBefore(dateDebut) || dateFin.isAfter(dateDebut) ) {
            throw new IllegalArgumentException( "La date fin doit etre posterieur a la date debut" );
        }
        ReservationKey key = new ReservationKey( idClient, idChalet );
        if ( reservationsMap.containsKey( key ) ) {
            throw new IllegalArgumentException( "Une reservation existe deja pour ce client et ce chalet" );
        }

        this.idClient = idClient;
        this.idChalet = idChalet;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        id++;
        statu = Status.CONFIRME;
        reservationsMap.put( key, this );
    }

    public int getIdClient() { return idClient; }
    public int getIdChalet() { return idChalet; }
    public LocalDate getDateDebut() { return dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public int getId(){ return this.id; }

    public void setIdClient( int idClient ) { this.idClient = idClient; }
    public void setIdChalet( int idChalet) { this.idChalet = idChalet; }
    public void setStatu( Status statu ) { this.statu = statu; }
    public Status getStatu() { return this.statu; }

    /**
     * methode pour modifier la date de debut d'une reservation
     * format localDate.of(AAAA, MM, JJ)
     * @param dateDebut : represente la date debut
     */
    public void setDateDebut( LocalDate dateDebut) {
            if (this.dateFin != null && (dateDebut.isAfter(dateFin) || dateDebut.isEqual(dateFin))) {
                throw new IllegalArgumentException("La date de début doit être antérieure à la date de fin.");
            }
        this.dateDebut = dateDebut; }

    public void setDateFin( LocalDate dateFin ) {
        if ( this.dateDebut == null ){
            throw new IllegalArgumentException("Veillez d'abord entrer la date de debut");
        }
        if ( dateFin.isBefore(dateDebut) || dateFin.isEqual(dateFin) ) {
            throw new IllegalArgumentException(" La date fin doit etre posterieur a la date debut ");
        }
        this.dateFin = dateFin; }

    @Override
    public String toString() {
        return "Reservation{" +
                "idClient=" + idClient +
                ", idChalet=" + idChalet +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                '}';
    }
}
