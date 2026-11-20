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
        Client ceClient = new Client("Sonia","789");
        System.out.println(ceClient);
        
        Prestation choix= new Prestation ('A');
        System.out.println(choix);
      
        PrestationExpress express = new PrestationExpress('A',true);
        System.out.println(express);
        
        PrestationStandard standard = new PrestationStandard('A');
        System.out.println(standard);
        
        PrestationIntensive intensive = new PrestationIntensive('A',3);
        System.out.println(intensive);
        
        LocalDateTime maintenant= LocalDateTime.now();
        Depot depot = new Depot (1,ceClient,choix,12,maintenant);
        System.out.println(depot);
        
        double[][] tabTarifs = {
            {8,12,14},
            {4,4.2,4.4},
            {3,4.5,5.25},
            {5,5,8}
        };
        
        Etablissement etablissement=new Etablissement("Pressing", tabTarifs);
        etablissement.afficher();
        
    Client ajout= new Client ("Sonia", "345");
    Client nouveau= new Client ("Jules", "1489");
        
      Client clientTrouve = etablissement.rechercher("Sonia","345");
        if (clientTrouve != null) {
    System.out.println("Client trouvé : " + clientTrouve.toString());
        } else {
    System.out.println("Client introuvable.");
}
    }
    
}
