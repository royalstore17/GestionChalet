package com.example.gestionchalet.controller;

import com.example.gestionchalet.dao.ChaletDAO;
import com.example.gestionchalet.model.Chalet;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class gestionChaletController {
    @FXML private TextField nomField;
    @FXML private TextField adresseField;
    @FXML private TextField prixField;
    @FXML private Spinner<Integer> capaciteSpinner;
    @FXML private TextArea descriptionArea;
    @FXML private Button validerButton;

    @FXML
    public void initialize() {
        // Initialiser le spinner de capacité
        SpinnerValueFactory<Integer> valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 20, 4);
        capaciteSpinner.setValueFactory(valueFactory);
    }

    private ChaletDAO chaletDAO = new ChaletDAO();

    @FXML
    public void afficherTousLesChalets(){
        List<Chalet> liste = chaletDAO.getTousLesChalets();
        for (Chalet chalet : liste) {
            System.out.println(chalet);
        }
    }

    @FXML
    private void handleValider() {
        try {
            String nom = nomField.getText();
            String adresse = adresseField.getText();
            int prix = Integer.parseInt(prixField.getText());
            int capacite = capaciteSpinner.getValue();
            String description = descriptionArea.getText();

            Chalet chalet = new Chalet(nom, adresse, prix, capacite);

            // Ici tu peux appeler un DAO pour l'enregistrer
            System.out.println("Chalet créé : " + chalet);

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur : " + e.getMessage());
            alert.showAndWait();
        }
    }
}
