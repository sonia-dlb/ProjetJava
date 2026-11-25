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
public class PrestationStandard extends Prestation {
    
    private char categorie; //catégorie du vêtement
    
    public PrestationStandard(char categorie){
        super(categorie);
    }
    
    @Override
    public String toString(){
        return super.toString() + " Standard";
    }
    
    @Override
    public double detachage (double[][]tabTarifs){
       double prix=0;
       if (categorie == 'A'){
       prix = tabTarifs[2][0];
       } else if(categorie=='B'){
           prix = tabTarifs[2][1];
       }else if (categorie == 'C'){
           prix = tabTarifs[2][2];
       }
       return prix;
       }
    
    @Override
    public double repassage (double[][]tabTarifs){
       double prix=0;
       if (categorie == 'A'){
       prix = tabTarifs[3][0];
       } else if(categorie=='B'){
           prix = tabTarifs[3][1];
       }else if (categorie == 'C'){
           prix = tabTarifs[3][2];
       }
       return prix;
       }
    
     
}
