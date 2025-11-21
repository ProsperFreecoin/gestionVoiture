/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import interfaces.Diagnostiquable;
import interfaces.Entretenable;

/**
 *
 * @author freecoin
 */
public class Moto extends Vehicule implements  Diagnostiquable,Entretenable{
    private boolean etatChaine;

    public Moto(){
    }
    public Moto(boolean etatChaine){
        super();
        this.etatChaine= etatChaine;
    }
    
    public boolean isEtatChaine() {
        return etatChaine;
    }
    public void setEtatChaine(boolean etatChaine) {
        this.etatChaine = etatChaine;
    }
    
    public void verifierChaine(){
        if (this.etatChaine==true){
            System.out.println("Votre chaine est en bon etat");
        }else{
            System.out.println("Vous avec un probleme de chaine");
        }
    }
    @Override
    public void effectuerDiagnostique(){
        if(this.getAnneeFabrication()>10){
            System.out.println("Verifiez les freins");
        }
    }

    @Override
    public boolean besoinEntretien() {
        return etatChaine;
    }
}
