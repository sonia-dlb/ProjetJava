/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */
package tppressing;
/**
 *
 * @author sonia
 */
public abstract class Prestation {
// attributs
    private char categorie; //catégorie du vêtement

    
  //Constructeur jamais abstrait
    public Prestation(char categorie){
       
      this.categorie=categorie;
    }
    
    @Override
    public String toString(){
        return "catégorie "+categorie;
    }
    
    //comportement pareil pour toutes les prestations, pas besoin d'abstrait
    public char getCategorie() {
    return this.categorie;
}
  
   //méthode qui permet de calculer le prix du lavage
    // ne peut pas être déclarée abstraite car a un corps
   public double lavage (double[][]tabTarifs){
       double prix=0;
       if (categorie == 'A'){
       prix = tabTarifs[0][0];
       } else if(categorie=='B'){
           prix = tabTarifs[0][1];
       }else if (categorie == 'C'){
           prix = tabTarifs[0][2];
       }
       return prix;
       }
       
   //méthode qui permet de calculer le prix du séchage
// ne peut pas être déclarée abstraite car à un corps utile à toutes les sous-classes
   public double sechage (double[][]tabTarifs){
       double prix=0;
       if (categorie == 'A'){
       prix = tabTarifs[1][0];
       } else if(categorie=='B'){
           prix = tabTarifs[1][1];
       }else if (categorie == 'C'){
           prix = tabTarifs[1][2];
       }
       return prix;
       }
   
    //méthode qui permet de calculer le prix du détachage
    // abstraite car inutile ici
   public abstract double detachage (double[][]tabTarifs);
   
   // abstraite car inutile ici
   public abstract double repassage (double[][]tabTarifs);
       
   
   //méthode qui permet de calculer le prix total de la prestation
  // ne peut pas être déclarée abstraite car à un corps
   public double nettoyage (double[][]tabTarifs){
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs)+ repassage(tabTarifs);
    } 
   
   // ne peut pas être déclarée abstraite car a un corps
   public String versFichier(){
       String ch = categorie+"";
       return ch;
    }
   }
