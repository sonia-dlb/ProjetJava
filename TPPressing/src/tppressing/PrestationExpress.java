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
        return super.toString() + " Prestation Express, repassage : "+repassage;
    }
}

