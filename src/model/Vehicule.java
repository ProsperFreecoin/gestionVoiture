/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author freecoin
 */
public abstract class Vehicule {
    private String marque;
    private String modele;
    private int nbreRoues;
    private int anneeFabrication;
    private float kilometrage;
    
    //Constructeurs
    public Vehicule(){
    }
    public Vehicule(String marque, String modele, int nbreRoues,int anneeFabrication,float kilometrage ){
        this.marque = marque;
        this.modele = modele;
        this.nbreRoues = nbreRoues;
        this.anneeFabrication = anneeFabrication;
        this.kilometrage = kilometrage;
    }

    //getters et setters
    public String getMarque() {
        return marque;
    }
    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }
    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getNbreRoues() {
        return nbreRoues;
    }
    public void setNbreRoues(int nbreRoues) {
        this.nbreRoues = nbreRoues;
    }

    public int getAnneeFabrication() {
        return anneeFabrication;
    }
    public void setAnneeFabrication(int anneeFabrication) {
        this.anneeFabrication = anneeFabrication;
    }

    public float getKilometrage() {
        return kilometrage;
    }
    public void setKilometrage(float kilometrage) {
        this.kilometrage = kilometrage;
    }
   // Methode de calcul du kilometrage
    public float calculerKilometrage(int temps , float distance){
        this.kilometrage = temps * distance;
        return this.kilometrage;
    }
    //Methode d'affichage
    public void afficher(){
        System.out.println("Votre vehicule est de marque "+ this.marque +
                " ; de modèle "+this.modele + " . Elle a "+this.nbreRoues+" roues et a éte fabriquée en "
                + this.anneeFabrication+" .Elle peut rouler au moins à "+ this.kilometrage);
    }
    
    
}//@Overide veut dire qu'on va ecraser le contenus de la methode qui se trouvais dans 
//la classe mère
