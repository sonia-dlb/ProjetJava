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
public class TPPressing {

    public static void main(String[] args) {
    
        //le tableau des tarifs
        double[][] tabTarifs = {
            {8,12,14},
            {4,4.2,4.4},
            {3,4.5,5.25},
            {5,5,8}
        };
        
        Etablissement etablissement=new Etablissement("Pressing", tabTarifs);
        
    Client client1=etablissement.ajouter("Sonia", "345");
    /*etablissement.ajouter("Jules", "1489");
    etablissement.afficher();
        
    Client clientTrouve = etablissement.rechercher("Sonia","345");
        if (clientTrouve != null) {
    System.out.println("Client trouvé : " + clientTrouve.toString());
        } else {
    System.out.println("Client introuvable.");
}*/
       
//calcul du prix prestation Standard (Catégorie B)
double prixStandard = etablissement.ajouter(client1, 'B');
System.out.println("Prix Prestation Standard (Cat. B) : " + prixStandard + " €");

etablissement.afficher();
        
        
    }
    
}
