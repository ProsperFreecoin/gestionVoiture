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
public class Voiture extends Vehicule implements  Diagnostiquable,Entretenable{
    private int nbrePortes;
    
    public Voiture(){
    }
    public Voiture(int nbrePortes){
        super();
        this.nbrePortes = nbrePortes;
    }
    
    public int getNbrePortes(){
        return nbrePortes;
    }
    public void setNbrePortes(int nbrePortes){
        this.nbrePortes= nbrePortes;
    }
    
    public void verifierNIveauHuile(){
        System.out.println("Vérification du niveau d'huile");
    }
    
    @Override
    public void effectuerDiagnostique(){
        if(this.getKilometrage()>100000){
            System.out.println("Révision recommandée") ;
        }else{
            System.out.println("Il vous reste "+(100000-this.getKilometrage())+ 
                    " km avant la revision.");
        }
    }

    @Override
    public boolean besoinEntretien() {
        return this.getKilometrage()>100000;
    }
   
}
