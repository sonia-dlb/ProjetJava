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
public class TPPressing {

    public static void main(String[] args) {
        Client ceClient = new Client("Sonia","789");
        System.out.println(ceClient);
        
        Prestation choix= new Prestation ('A');
        System.out.println(choix);
      
        PrestationExpress express = new PrestationExpress('A',true);
        System.out.println(express);
        
        PrestationStandard standard = new PrestationStandard('A');
        System.out.println(standard);
        
        PrestationIntensive intensive = new PrestationIntensive('A',3);
        System.out.println(intensive);
    }
    
}
