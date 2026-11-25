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
public class Prestation {
// attributs
    private char categorie; //catégorie du vêtement

    
  //Constructeur
    public Prestation(char categorie){
       
      this.categorie=categorie;
    }
    
    @Override
    public String toString(){
        return "catégorie "+categorie;
    }
    
    public char getCategorie() {
    return this.categorie;
}
  
   //méthode qui permet de calculer le prix du lavage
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
   public double detachage (double[][]tabTarifs){
       return 0;
       }
   
   
   public double repassage (double[][]tabTarifs){
       return 0;
       }
   
   //méthode qui permet de calculer le prix total de la prestation
   public double nettoyage (double[][]tabTarifs){
        return lavage(tabTarifs) + sechage(tabTarifs) + detachage(tabTarifs)+ repassage(tabTarifs);
    } 
   
   public String versFichier(){
       String ch = categorie+"";
       return ch;
    }
   }
