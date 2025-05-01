package com.example.gestionchalet.controller;

import com.example.gestionchalet.dao.ChaletDAO;
import com.example.gestionchalet.dao.ClientDAO;
import com.example.gestionchalet.dao.EmployeDAO;
import com.example.gestionchalet.dao.ReservationDAO;
import com.example.gestionchalet.model.Chalet;
import com.example.gestionchalet.model.Client;
import com.example.gestionchalet.model.Employe;
import com.example.gestionchalet.model.Reservation;
import javafx.fxml.FXML;

import java.util.List;

public class MenuController {

    private final ChaletDAO chaletDAO = new ChaletDAO();
    private final EmployeDAO employeDAO = new EmployeDAO();
    private final ClientDAO clientDAO = new ClientDAO();
    private final ReservationDAO reservationDAO = new ReservationDAO();

    @FXML
    private void handleAfficherChalets() {
        List<Chalet> chalets = chaletDAO.getTousLesChalets();
        chalets.forEach(System.out::println); // À remplacer plus tard par affichage TableView
    }

    @FXML
    private void handleAfficherEmployes() {
        List<Employe> employes = employeDAO.getTousLesEmployes();
        employes.forEach(System.out::println);
    }

    @FXML
    private void handleAfficherClients() {
        List<Client> clients = clientDAO.getTousLesClients();
        clients.forEach(System.out::println);
    }

    @FXML
    private void handleAfficherReservations() {
        List<Reservation> reservations = reservationDAO.getToutesLesReservations();
        reservations.forEach(System.out::println);
    }
}
