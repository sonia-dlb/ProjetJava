/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */
package tppressing;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Scanner;

/**
 *
 * @author sonia
 */
public class TPPressing {

    public static void main(String[] args) throws IOException {
    
        Scanner sc = new Scanner(System.in);
        
        //le tableau des tarifs
        double[][] tabTarifs = {
            {8,12,14},
            {4,4.2,4.4},
            {3,4.5,5.25},
            {5,5,8}
        };
       
        //initialisation de l'établissement
        Etablissement etablissement=new Etablissement("Pressing", tabTarifs);
        etablissement.depuisFichierClients();
        etablissement.depuisFichierClients();
        etablissement.afficher();
     
     //  etablissement.ajouter("Sonia", "345");
     //  etablissement.ajouter("Coco", "1489","coco@epfedu.fr");
     //  etablissement.ajouter("Toto", "678");
  
     //menu
     int choix =0;
    
     do{
     System.out.println("");    
     System.out.println("1. Effectuer un dépôt");
     System.out.println("2. Effectuer un retrait");
     System.out.println("3. Lister les dépôts d'une date");
     System.out.println("4. Lister les dépôts d'un client sur une période");
     System.out.println("5. Quitter");
     System.out.print("Votre choix : ");
  
     choix =sc.nextInt();
     sc.nextLine();
  
     switch (choix){
      case 1 -> etablissement.deposer();
          
      case 2 -> etablissement.retirer();
      case 3 -> {
          System.out.println("Entrez la date (AAAA-MM-JJ) : ");
          String dateRech=sc.nextLine();
          LocalDate date =LocalDate.parse(dateRech); //convertir le string en LocalDate
          etablissement.lister(date);
            }
      case 4 -> {
          System.out.print("Nom du client : ");
          String nom = sc.nextLine();
          System.out.print("Téléphone du client : ");
          String tel = sc.nextLine();
          System.out.print("Date de début (AAAA-MM-JJ) : ");
          LocalDate deb = LocalDate.parse(sc.nextLine());
          System.out.print("Date de fin (AAAA-MM-JJ) : ");
          LocalDate fin = LocalDate.parse(sc.nextLine());
          etablissement.lister(nom, tel, deb, fin);
            } 
      case 5 -> {          
      }
      default -> System.out.println("Choix invalide. Réessayez.");
      }
     }while (choix!=5);
     sc.close();

     etablissement.versFichierClients();
     etablissement.versFichierDepots();  
  
  
    /*    
    Client clientTrouve = etablissement.rechercher("Sonia","345");
        if (clientTrouve != null) {
    System.out.println("Client trouvé : " + clientTrouve.toString());
        } else {
    System.out.println("Client introuvable.");
}
       
//calcul du prix prestation Standard (Catégorie B)
double prixStandard = etablissement.ajouter(client1, 'B');
System.out.println("Prix Prestation Standard (Cat. B) : " + prixStandard + " €");

etablissement.afficher();*/
        
      
    }
   
}
