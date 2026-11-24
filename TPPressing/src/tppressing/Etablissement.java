/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */

package tppressing;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.Scanner;
/**
 *
 * @author sonia
 */
public class Etablissement {
    private String nom;
    private int nbreClients;
    private int nbreDepots;
    private Client[] tabClients;
    private Depot[]tabDepots;
    private double[][]tabTarifs;
    private static final int MAX_CLIENTS = 3;
    private static final int MAX_DEPOTS = 6;
    /*private static final String FICH_DEPOTS= ;*/
    
    
    public Etablissement (String nom, double[][]tabTarifs){
        this.nom=nom;
        this.tabTarifs=tabTarifs;
        this.nbreClients = 0;
        this.nbreDepots = 0;
        this.tabClients = new Client[MAX_CLIENTS];
        this.tabDepots = new Depot[MAX_DEPOTS];
    }
    
    public void afficher(){
        
       System.out.println("Nom de l'établissement : "+nom); //affiche le nom de l'etablissement
       System.out.println("Tarifs : ");
       
       //affiche la grille des tarifs
       String[]prestations = {"lavage    ", "séchage   ", "détachage ", "repassage "};
       System.out.println("                  A       B      C");
        for (int i = 0;i<tabTarifs.length;i++){
            System.out.print(prestations[i]+"\t");
  
            for (int j = 0; j<tabTarifs[i].length;j++){
                System.out.print(tabTarifs[i][j]+" €\t");
            }
            System.out.println();
        }
    System.out.println(" ");

    // afficher les depots
    System.out.println("Liste des dépôts (" + this.nbreDepots + ")");
    for (int i = 0; i < this.nbreDepots; i++) {
        System.out.println(this.tabDepots[i].toString());
    }
       
    }
    
   /*méthode qui permet d’ajouter un client au tableau des clients de l’établissement,
   en donnant son nom et son numéro de téléphone*/
    
    public Client ajouter (String nom, String tel){
        if(this.nbreClients>=MAX_CLIENTS){ //le nbre de clients max est atteint
            return null; 
        } 
        Client nouveau= new Client(nom, tel);
        
        //insérer le nouveau client dans le tableau
        int i= this.nbreClients - 1;
        while (i>=0 && this.tabClients[i].placerApres(nouveau)){
            this.tabClients[i+1]= this.tabClients[i];
            i--;
        }
        this.tabClients[i+1]=nouveau; 
        this.nbreClients++;
        
        return nouveau;
    }
    
    //méthode qui permet d’ajouter un client en donnant, en plus, son adresse électronique
    public Client ajouter (String nom, String tel,String email){
        
        if(this.nbreClients>=MAX_CLIENTS){ //le nbre de clients max est atteint
            return null; 
        } 
        Client nouveau= new Client(nom, tel, email);
        
     //insérer le nouveau client dans le tableau
        int i= this.nbreClients - 1;
        while (i>=0 && this.tabClients[i].placerApres(nouveau)){
            this.tabClients[i+1]= this.tabClients[i];
            i--;
        }
        this.tabClients[i+1]=nouveau; 
        this.nbreClients++;
        
        return nouveau;
    }
    
    /*méthode qui permet de rechercher, dans le tableau de clients de l’établissement, 
    le client correspondant aux nom et numéro de téléphone donnés*/
    public Client rechercher (String nom, String tel){
    
        for (int i = 0; i<this.nbreClients; i++){
            if (this.tabClients[i].Egal(nom,tel)){
                return this.tabClients[i];
        }
      }
    return null; //le client n'a pas été trouvé
    
    }
    
    // //méthode qui permet d’ajouter un dépôt pour une prestation express
    public double ajouter (Client client, char categorie, boolean repassage){
        if(this.nbreClients>=MAX_DEPOTS){ //le nbre de depots max est atteint
            return -1;
        } 
        Prestation prest = new PrestationExpress(categorie, repassage);
        double prix = prest.nettoyage(this.tabTarifs);
        
        Depot nvDepot= new Depot(this.nbreDepots +1,client,prest,prix,LocalDateTime.now());
        this.tabDepots[this.nbreDepots] = nvDepot;
        this.nbreDepots++;
    
    return prix;
    }
    
    //méthode qui permet d’ajouter un dépôt pour une prestation standard
    public double ajouter (Client client, char categorie){
        if(this.nbreClients>=MAX_DEPOTS){ //le nbre de depots max est atteint
            return -1;
    }
        Prestation prest = new PrestationStandard(categorie);
        double prix = prest.nettoyage(this.tabTarifs);
        
        Depot nvDepot= new Depot(this.nbreDepots +1,client,prest,prix,LocalDateTime.now());
        this.tabDepots[this.nbreDepots] = nvDepot;
        this.nbreDepots++;
    
    return prix;
    } 
    
    //méthode qui permet d’ajouter un dépôt pour une prestation intensive
    public double ajouter (Client client, char categorie, int typeTache){
        if(this.nbreClients>=MAX_DEPOTS){ //le nbre de depots max est atteint
            return -1;
    }
        Prestation prest = new PrestationIntensive(categorie, typeTache);
        double prix = prest.nettoyage(this.tabTarifs);
        
        Depot nvDepot= new Depot(this.nbreDepots +1,client,prest,prix,LocalDateTime.now());
        this.tabDepots[this.nbreDepots] = nvDepot;
        this.nbreDepots++;
    
    return prix;
    }
    
    public void deposer(){
        Scanner sc=new Scanner (System.in);
        System.out.println("Quel est votre nom ?");
        String nom = sc.nextLine(); 
        System.out.println("Quel est votre numéro de téléphone ?");
        String tel = sc.nextLine();
        
        //recherche du client 
        Client client = rechercher(nom,tel);
        if (client == null){ //si le client n'existe pas, on le crée
            System.out.print("Nouveau client ! Entrez l'email ou appuyez sur entrée : ");
            String email = sc.nextLine();
            if (email==null){
                client = ajouter(nom,tel);               
        } else {
                client = ajouter(nom,tel,email);
            }           
     }
       
        sc=new Scanner(System.in);
        System.out.println("Quelle est la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd) ?");
        char categorie=sc.next().charAt(0);
     
      if (categorie!='A' || categorie!='B' || categorie!='C'){
          System.out.println("Cette catégorie n'existe pas. Veuillez renseigner la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd)");      
        }
      
     System.out.print("Type de prestation (1: Express, 2: Standard, 3: Intensive) : ");
     int choix = sc.nextInt();  
     
     if (choix>3 || choix<1){
          System.out.println("Cette prestation n'existe pas. Veuillez renseigner le type de prestation (1: Express, 2: Standard, 3: Intensive) : ");
     }
     double prix=0;
     if(choix==1){
         System.out.println("Souhaitez-vous un repassage ? (true ou false)");
         boolean repassage = sc.nextBoolean();
         prix=ajouter(client,categorie,repassage);
     }
         if(choix==2){
             prix=ajouter(client,categorie);
    }
      if(choix==3){
             System.out.println("Type de tâches : (1 : sueur, 2 : vin, 3 : graisse, 4 : encre)");
             int typeTache=sc.nextInt();
             prix=ajouter(client,categorie,typeTache);
    }
     
      System.out.println("Le dépôt a été enregistré ! Le prix de la prestation est de "+prix+" €");
    }
    
    public void retirer(){
       Scanner sc = new Scanner(System.in);
       System.out.println("Nom du client pour le retrait");
       String nom = sc.nextLine();
       System.out.println("Numéro de téléphone du client pour le retrait");
       String tel = sc.nextLine();
       
       Client client = rechercher(nom,tel);
       if (client == null) {
        System.out.println("Client introuvable.");
       }
       
       System.out.println("Dépots en attente pour "+nom+" : ");
       for (int i =0; i<this.nbreDepots;i++){
           if(tabDepots[i].Client.equals(client)&& this.tabDepots[i].dateR=null);
       }
    }
    
   /* //méthode qui permet de sauvegarder dans un fichier texte les informations contenues dans le tableau des clients
    public void versFichierClients()throwsIoException{
        FileWriter fw = new FileWriter(FICH_CLIENT);
        for (int i = 0;i<nbreClients;i++){
            String chaine = tabClients[i].versFichier();
                fw.write(chaine+System.lineSeparator);
        }
        fw.close();
    }
    
    
    public void depuisFivhier()throwsIOExceptions{
        FileReader fr = new FileReader(FICH_CLIENT);  
        BufferReader br = new BufferReader (fr);
        String ligne = br.readline();
        nbreClients=0;
    
        while (ligne != null){
            String[]infos=ligne.Split(":");
            Client cl = null;
            if(infos.length == 3)
                cl = new Client(info[0],info[1],info[0]);
            else
                cl = new Client(info[0],info[1]);
    
            tabClients[nbreClients]=cl;
            nbreClients++;
            ligne = br.redline();
        }
    fr.close();
        
    }*/
}

