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
    
    public PrestationStandard(char categorie){
        super(categorie);
    }
    
    @Override
    public String toString(){
        return super.toString() + " Prestation Standard";
    }
}
