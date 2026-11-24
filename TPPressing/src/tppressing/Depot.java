/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */
package tppressing;
import java.time.LocalDateTime;
/**
 *
 * @author sonia
 */
public class Depot {
    private int num;//numéro du dépôt
    private Client client; //client qui a déposé le vêtement
    private Prestation prest; //prestation choisie
    private double prix; //prix de la prestation
    private LocalDateTime dateD; //jour et heure auxquels le dépôt a été effectué
    private LocalDateTime dateR; //jour et heure auxquels le client a récupéré le vêtement
    
    public Depot (int num, Client client, Prestation prest, double prix, LocalDateTime dateD){
        this.num=num;
        this.client=client;
        this.prest=prest;
        this.prix=prix;
        this.dateD=dateD;
    }
    
     @Override
    public String toString(){
        return "numéro du dépot : "+num+", "+client+", prestation : "+prest+", prix : "+prix+" €, date du dépot : "+dateD;
    }
    
    //méthode qui permet d’enregistrer les jour et heure de récupération du vêtement
    public void retirer(){
        this.dateR=LocalDateTime.now();
    }
    
}
