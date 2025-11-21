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
public class Camion extends Vehicule implements  Diagnostiquable,Entretenable{
    private float capacite;

    public Camion(){
    }
    public Camion(float capacite){
        super();
        this.capacite= capacite;
    }
    
    public float getCapacite() {
        return capacite;
    }
    public void setCapacite(float capacite) {
        this.capacite = capacite;
    }
    public void suspension(){
        System.out.println("Verifier suspension");
    }

    @Override
    public void effectuerDiagnostique() {
        if(this.capacite>15){
            System.out.println("Vérifier suspension : État normal");
        }
    }

    @Override
    public boolean besoinEntretien() {
        return this.capacite>15;
    }
}
