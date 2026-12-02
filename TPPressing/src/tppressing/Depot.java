/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */
package tppressing;
import java.time.LocalDateTime;
import java.time.LocalDate;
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
    
    public boolean Egal (LocalDate d){
        return this.dateD.toLocalDate().equals(d);
    }
    
    public boolean Egal (String nom, String tel, LocalDate dateDeb, LocalDate dateFin){
        LocalDate dateDepot=this.dateD.toLocalDate();
        boolean Periode = !dateDepot.isBefore(dateDeb) && !dateDepot.isAfter(dateFin);
        return this.client.Egal(nom,tel)&& Periode;
    }
            
       
    public void DateR(LocalDateTime dateR){
        this.dateR = dateR;
    }
    
    //méthode qui permet d’enregistrer les jour et heure de récupération du vêtement
    public void retirer(){
        this.dateR=LocalDateTime.now();
    }
    
    public boolean enAttente (Client cl){
        if (cl == null){
            return false;
        }
        return this.client.equals(cl)&& this.dateR==null;
    }
    
     //méthode qui retourne sous forme d’une chaîne de caractères les informations
    public String versFichier(){
        String ch = num+" : "+dateD;
        if (dateR!=null){
            ch+=" : "+dateR;
        }
        ch+= System.lineSeparator() + client.versFichier();
        ch+= System.lineSeparator() + prest.versFichier()+" : "+prix;
        return ch;
    }
}
