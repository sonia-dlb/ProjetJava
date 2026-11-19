/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */
package tppressing;
import java.util.Scanner;
/**
 *
 * @author sonia
 */
public class Prestation {
// attributs
    private char categorie; //catégorie du vêtement
    private Scanner sc;
    
  //Constructeur
    public Prestation(char categorie){
        /*sc=new Scanner(System.in);
        System.out.println("Quelle est la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd) ?");
        categorie=sc.next().charAt(0);
     
      if (categorie!='A' || categorie!='B' || categorie!='C'){
          System.out.println("Cette catégorie n'existe pas. Veuillez renseigner la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd)");   
      
        }*/
      this.categorie=categorie;
    }
    
    @Override
    public String toString(){
        return "catégorie : "+categorie;
    }
       
}
