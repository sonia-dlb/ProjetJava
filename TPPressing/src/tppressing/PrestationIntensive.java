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
public class PrestationIntensive extends PrestationStandard{
    private int typeTache; //type de la tache à nettoyer (1 : sueur, 2 : vin, 3 : graisse, 4 : encre)
    private static final double[] MAJORATIONS = null; //majorations appliquées pour chaque type de tache
    
    
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    
     @Override
    public String toString(){
        return super.toString() + " Prestation Intensive, type de tache : "+typeTache;
    }
}
