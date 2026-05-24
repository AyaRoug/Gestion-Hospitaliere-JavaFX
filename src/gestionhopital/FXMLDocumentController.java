/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionhopital;

import classes.beans.Patient;
import classes.beans.PatientService;
import javafx.scene.control.ButtonType;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author pc
 */
public class FXMLDocumentController implements Initializable {
    
    
    @FXML
    private TextField txtId;
    @FXML
    private TextField txtCin;
    @FXML
    private TextField txtNom;
    @FXML
    private TextField txtPrenom;
    @FXML
    private TextField txtTelephone;
    @FXML
    private TextField txtMaladie;
    @FXML
    private TextField txtRecherche;
    @FXML
    private TableView<Patient> tablePatients;
    
    // Les colonnes du tableau 
    @FXML
    private TableColumn<Patient, Integer> colId;
    @FXML
    private TableColumn<Patient, String> colCin;
    @FXML
    private TableColumn<Patient, String> colNom;
    @FXML
    private TableColumn<Patient, String> colPrenom;
    @FXML
    private TableColumn<Patient, String> colTelephone;
    @FXML
    private TableColumn<Patient, String> colMaladie;
    
    
    private PatientService service = new PatientService();
    private ObservableList<Patient> liste = FXCollections.observableArrayList();
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCin.setCellValueFactory(new PropertyValueFactory<>("cin"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        colMaladie.setCellValueFactory(new PropertyValueFactory<>("maladie"));

        chargerPatients();

        tablePatients.getSelectionModel().selectedItemProperty()
            .addListener((obs, ancien, nouveau) -> {
                if (nouveau != null) remplirChamps(nouveau);
            });

        txtRecherche.textProperty().addListener((obs, ancien, nouveau) -> {
            rechercherPatient(nouveau);
        });
    }  
    

    private void chargerPatients() {
        liste.clear();
        liste.addAll(service.getAllPatients());
        tablePatients.setItems(liste);
    }

    private void remplirChamps(Patient p) {
        txtId.setText(String.valueOf(p.getId()));
        txtCin.setText(p.getCin());
        txtNom.setText(p.getNom());
        txtPrenom.setText(p.getPrenom());
        txtTelephone.setText(p.getTelephone());
        txtMaladie.setText(p.getMaladie());
    }

    private void viderChamps() {
        txtId.clear(); txtCin.clear(); txtNom.clear();
        txtPrenom.clear(); txtTelephone.clear(); txtMaladie.clear();
    }

    @FXML
    private void ajouterPatient() {
        if (txtCin.getText().isEmpty() || txtNom.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Champs obligatoires", "CIN et Nom sont obligatoires.");
            return;
        }
        Patient p = new Patient();
        p.setCin(txtCin.getText());
        p.setNom(txtNom.getText());
        p.setPrenom(txtPrenom.getText());
        p.setTelephone(txtTelephone.getText());
        p.setMaladie(txtMaladie.getText());
        service.addPatient(p);
        chargerPatients();
        viderChamps();
        showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient ajouté.");
    }

    @FXML
    private void modifierPatient() {
        if (txtId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Sélection requise", "Sélectionnez un patient dans le tableau.");
            return;
        }
        Patient p = service.getPatientById(Integer.parseInt(txtId.getText()));
        if (p == null) return;
        p.setCin(txtCin.getText());
        p.setNom(txtNom.getText());
        p.setPrenom(txtPrenom.getText());
        p.setTelephone(txtTelephone.getText());
        p.setMaladie(txtMaladie.getText());
        service.updatePatient(p);
        chargerPatients();
        viderChamps();
        showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient modifié.");
    }

    @FXML
    private void supprimerPatient() {
        if (txtId.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Sélection requise", "Sélectionnez un patient à supprimer.");
            return;
        }
        Alert confirm;
        confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Confirmer la suppression ?", ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(r -> {
            if (r == ButtonType.YES) {
                service.deletePatient(Integer.parseInt(txtId.getText()));
                chargerPatients();
                viderChamps();
            }
        });
    }

    private void rechercherPatient(String motCle) {
        if (motCle == null || motCle.isEmpty()) {
            chargerPatients();
            return;
        }
        List<Patient> resultats = service.rechercherParNomOuPrenom(motCle);
        liste.clear();
        liste.addAll(resultats);
        tablePatients.setItems(liste);
    }

    private void showAlert(Alert.AlertType type, String titre, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}