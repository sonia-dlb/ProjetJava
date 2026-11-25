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
    private static final double[] MAJORATIONS = {0.1,0.2,0.3,0.4}; //majorations appliquées pour chaque type de tache
    
    
    public PrestationIntensive(char categorie, int typeTache){
        super(categorie);
        this.typeTache=typeTache;
    }
    
     @Override
    public String toString(){
        return super.toString() + " Intensive, type de tache : "+typeTache;
    }
    
    //lavage avec majoration
    @Override
    public double lavage(double[][]tabTarifs){
    double prix=super.lavage(tabTarifs);
    return prix*(1+MAJORATIONS[this.typeTache-1]); //-1 car les taches sont de 1 à 4 et le tableau de 0 à 3
    }
    
    //detachage avec majoration
    @Override
    public double detachage(double[][]tabTarifs){
    double prix=super.detachage(tabTarifs);
    return prix*(1+MAJORATIONS[this.typeTache-1]); //-1 car les taches sont de 1 à 4 et le tableau de 0 à 3
  }
    
    @Override
    public String versFichier(){
        String ch=super.versFichier()+ " : "+typeTache;
        return ch;
    }
}
