/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */

package tppressing;
import java.util.Arrays;
/**
 *
 * @author sonia
 */
public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[]tabDepots;
    private double[][]tabTarifs;
    private static final int MAX_CLIENTS = 3;
    private static final int MAX_DEPOTS = 6;
    
    
    public Etablissement (String nom, double[][]tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }
    
    public void afficher(){
        
       System.out.println("Nom de l'établissement : "+nom); //affiche le nom de l'etablissement
       System.out.println("Tarifs : ");
       
       //affiche la grille des tarifs
       String[]prestations = {"lavage    ", "séchage   ", "détachage ", "repassage "};
       System.out.println("                  A       B      C");
        for (int i = 0;i<tabTarifs.length;i++){
            System.out.print(prestations[i]+"\t");
  
            for (int j = 0; j<tabTarifs[i].length;j++){
                System.out.print(tabTarifs[i][j]+" €\t");
            }
            System.out.println();
        }
        
        //affiche la liste des clients
        System.out.println("Liste des clients (" + this.nbreClients + ")");
        for (int i = 0; i < this.nbreClients; i++) {
            System.out.println(this.tabClients[i].toString());
        }
    }
    
   /*méthode qui permet d’ajouter un client au tableau des clients de l’établissement,
   en donnant son nom et son numéro de téléphone*/
    
    public Client ajouter (String nom, String tel){
        if(this.nbreClients>=MAX_CLIENTS){ //le nbre de clients max est atteint
            return null; 
        } 
        Client nouveau= new Client(nom, tel);
        
        //insérer le nouveau client dans le tableau
        int i= this.nbreClients - 1;
        while (i>=0 && this.tabClients[i].placerApres(nouveau)){
            this.tabClients[i+1]= this.tabClients[i];
            i--;
        }
        this.tabClients[i+1]=nouveau; 
        this.nbreClients++;
        
        return nouveau;
    }
    
    //méthode qui permet d’ajouter un client en donnant, en plus, son adresse électronique
    public Client ajouter (String nom, String tel,String email){
        
        if(this.nbreClients>=MAX_CLIENTS){ //le nbre de clients max est atteint
            return null; 
        } 
        Client nouveau= new Client(nom, tel, email);
        
     //insérer le nouveau client dans le tableau
        int i= this.nbreClients - 1;
        while (i>=0 && this.tabClients[i].placerApres(nouveau)){
            this.tabClients[i+1]= this.tabClients[i];
            i--;
        }
        this.tabClients[i+1]=nouveau; 
        this.nbreClients++;
        
        return nouveau;
    }
    
    /*méthode qui permet de rechercher, dans le tableau de clients de l’établissement, 
    le client correspondant aux nom et numéro de téléphone donnés*/
    public Client rechercher (String nom, String tel){
    
        for (int i = 0; i<this.nbreClients; i++){
            if (this.tabClients[i].Egal(nom,tel)){
                return this.tabClients[i];
        }
      }
    return null; //le client n'a pas été trouvé
    
    }
}

