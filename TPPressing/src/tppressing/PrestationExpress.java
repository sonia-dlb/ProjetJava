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
public class PrestationExpress extends Prestation {
    private boolean repassage;
    
    public PrestationExpress(char categorie, boolean repassage){
        super(categorie);
        this.repassage= repassage;
     
    }
    @Override
    public String toString(){
        return super.toString() + " Express, repassage : "+repassage;
    }
    
    @Override
    public double repassage(double[][]tabTarifs){
        return 0;
    }
    
    @Override
    public double detachage(double[][]tabTarifs){
        return 0;
    }
    
    //le client choisi s'il veut un repassage
    @Override
    public double nettoyage(double[][]tabTarifs){
        double prix=super.nettoyage(tabTarifs);
        if (repassage){
         if (getCategorie() == 'A'){
       prix += tabTarifs[3][0];
       } else if(getCategorie()=='B'){
           prix += tabTarifs[3][1];
       }else if (getCategorie() == 'C'){
           prix += tabTarifs[3][2];
            }
        }
       return prix;
    }
    
    @Override
    public String versFichier(){
        String ch = super.versFichier()+" : "+repassage;
        return ch;
    }
}

