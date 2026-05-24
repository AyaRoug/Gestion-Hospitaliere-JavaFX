/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package classes.beans;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author pc
 */
@Entity
@Table(name = "patient") // Fait le lien avec la table MySQL
public class Patient {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Pour l'auto-incrément de l'ID
    @Column(name = "id")
    private int id;
    
    @Column(name = "nom")
    private String nom;
    
    @Column(name = "prenom")
    private String prenom;
    
    @Column(name = "cin")
    private String cin;
    
    @Column(name = "telephone")
    private String telephone;
    
    @Column(name = "maladie")
    private String maladie;

    /**
     * Get the value of maladie
     *
     * @return the value of maladie
     */
    public String getMaladie() {
        return maladie;
    }

    /**
     * Set the value of maladie
     *
     * @param maladie new value of maladie
     */
    public void setMaladie(String maladie) {
        this.maladie = maladie;
    }

    /**
     * Get the value of telephone
     *
     * @return the value of telephone
     */
    public String getTelephone() {
        return telephone;
    }

    /**
     * Set the value of telephone
     *
     * @param telephone new value of telephone
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }


    /**
     * Get the value of cin
     *
     * @return the value of cin
     */
    public String getCin() {
        return cin;
    }

    /**
     * Set the value of cin
     *
     * @param cin new value of cin
     */
    public void setCin(String cin) {
        this.cin = cin;
    }


    /**
     * Get the value of prenom
     *
     * @return the value of prenom
     */
    public String getPrenom() {
        return prenom;
    }

    /**
     * Set the value of prenom
     *
     * @param prenom new value of prenom
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    /**
     * Get the value of nom
     *
     * @return the value of nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Set the value of nom
     *
     * @param nom new value of nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }


    /**
     * Get the value of id
     *
     * @return the value of id
     */
    public int getId() {
        return id;
    }

    /**
     * Set the value of id
     *
     * @param id new value of id
     */
    public void setId(int id) {
        this.id = id;
    }

    public Patient() {  //(Obligatoire pour Hibernate)
    }

    public Patient(String nom, String prenom, String cin, String telephone, String maladie) {
        this.nom = nom;
        this.prenom = prenom;
        this.cin = cin;
        this.telephone = telephone;
        this.maladie = maladie;
    }

    @Override
    public String toString() {
        return "Patient{" + "nom=" + nom + ", prenom=" + prenom + ", cin=" + cin + ", telephone=" + telephone + ", maladie=" + maladie + '}';
    }
    
    
}
