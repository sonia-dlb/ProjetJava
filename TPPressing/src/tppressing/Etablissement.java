/*Sonia DE LA BIGNE
 * Elise FOURESTIER
 * TP Pressing
 * Novembre 2026
 * Groupe DA
 */

package tppressing;
import java.io.BufferedReader;
import java.time.LocalDate;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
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
    private static final int MAX_CLIENTS = 6;
    private static final int MAX_DEPOTS = 10;
    private static final String FICH_CLIENTS="FichierClients.txt";
    private static final String FICH_DEPOTS="FichierDépots.txt";
    
    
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
    for (int i = 0; i < this.nbreClients; i++) {
        
        System.out.println(this.tabClients[i]);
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
    
    public void deposer() throws IOException{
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
            if (email.isEmpty()){
                client = ajouter(nom,tel);               
        } else {
                client = ajouter(nom,tel,email);
            }           
     }
       
        sc=new Scanner(System.in);
        
        System.out.println("Quelle est la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd) ?");
        char categorie=sc.next().charAt(0);
     
      while (categorie!='A' && categorie!='B' && categorie!='C'){
          System.out.println("Cette catégorie n'existe pas. Veuillez renseigner la catégorie du vêtement : A (léger), B (poids moyen) ou C (lourd)");      
          categorie=sc.next().charAt(0);
      }
      
     System.out.print("Type de prestation (1: Express, 2: Standard, 3: Intensive) : ");
     int choix = sc.nextInt();  
     
     while (choix>3 || choix<1){
          System.out.println("Cette prestation n'existe pas. Veuillez renseigner le type de prestation (1: Express, 2: Standard, 3: Intensive) : ");
          choix = sc.nextInt();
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
     versFichierDepots();
      System.out.println("Le dépôt a été enregistré ! Le prix de la prestation est de "+prix+" €");
    }
    
    public void retirer() throws IOException{
       Scanner sc = new Scanner(System.in);
       System.out.println("Nom du client pour le retrait");
       String nom = sc.nextLine();
       System.out.println("Numéro de téléphone du client pour le retrait");
       String tel = sc.nextLine();
       
       Client client = rechercher(nom,tel);
       if (client == null) {
        System.out.println("Client introuvable.");
        return;
       }
       
       System.out.println("Dépots en attente pour "+nom+" : ");
       boolean aDepot = false;
       
       int[]indices = new int[this.nbreDepots];
       int compteurAttente=0;
       
       for (int i =0; i<this.nbreDepots;i++){
           if(tabDepots[i].enAttente(client)){
               compteurAttente++;
               System.out.println(compteurAttente +" . "+tabDepots[i].toString());
               indices[compteurAttente-1]=i;        
           aDepot = true;
        }
       }
    
        if (!aDepot){
            System.out.println("Aucun dépôt à retirer pour le moment.");
            System.out.println("");
        }else {
           System.out.println("Entrez le numéro du dépôt à retirer : ");
           int choix = sc.nextInt();
           sc.nextLine();
           
           if (choix>=1 && choix<=compteurAttente){
               int num = indices[choix-1];
               
              tabDepots[num].DateR(LocalDateTime.now()); 
              versFichierDepots();
           }
        }      
    System.out.println(""); 
    }
    
     // afficher la liste des depots à une date donnée
    public void lister (LocalDate dateD){
    System.out.println("--- Liste des dépôts du "+dateD+" ---");
    for (int i = 0; i < this.nbreDepots; i++) {
        if (this.tabDepots[i].Egal(dateD)){
        System.out.println(this.tabDepots[i].toString());
            }
         }
    }
    
//méthode qui affiche la liste de tous les dépôts effectués par un client entre deux dates données (incluses).
   public void lister(String nom, String tel, LocalDate dateDeb, LocalDate dateFin){
   Client client = rechercher(nom, tel);
    if (client == null) {
        System.out.println("Client introuvable.");
        return;
    }
    
    System.out.println("--- Liste des dépôts de "+nom+" dans la période du "+dateDeb+" au "+dateFin+" ---");
     boolean aDepot=false;
     for (int i = 0; i < this.nbreDepots; i++) {
       if (this.tabDepots[i].Egal(nom,tel,dateDeb,dateFin)){
            
           System.out.println(this.tabDepots[i].toString());
            aDepot=true;
       }
    } 
  
    if (!aDepot) {
        System.out.println("Aucun dépôt trouvé pour ce client sur cette période.");
    }
    System.out.println(""); 
   
   } 
    
    
    
 //méthode qui permet de sauvegarder dans un fichier texte les informations contenues dans le tableau des clients
    public void versFichierClients() throws IOException{
        FileWriter fw = new FileWriter(FICH_CLIENTS);
        for (int i = 0;i<nbreClients;i++){
            String chaine = tabClients[i].versFichier();
                fw.write(chaine+System.lineSeparator());
        }
        fw.close();
    }
    
        
  //méthode qui permet de charger le tableau des clients à partir d’un fichier texte
    public void depuisFichierClients() throws IOException {
        FileReader fr = new FileReader(FICH_CLIENTS);  
        BufferedReader br = new BufferedReader (fr);
        String ligne = br.readLine();
        nbreClients=0;
    
        while (ligne != null){
            String[]info=ligne.split(" : ");
            Client cl = null;
            if(info.length == 3)
                cl = new Client(info[0],info[1],info[2]);
            else
                cl = new Client(info[0],info[1]);
    
            tabClients[nbreClients]=cl;
            nbreClients++;
            ligne = br.readLine();
        }
    fr.close();
        
    }
    
  //méthode qui permet de sauvegarder dans un fichier texte les informations contenues dans le tableau des dépots
    public void versFichierDepots() throws IOException{
        FileWriter fw = new FileWriter(FICH_DEPOTS);
        for (int i = 0;i<nbreDepots;i++){
            String chaine = tabDepots[i].versFichier();
                fw.write(chaine+System.lineSeparator());
        }
        fw.close();
    }  
    
    //méthode qui permet de charger le tableau des dépots à partir d’un fichier texte
    public void depuisFichierDepots() throws IOException {
        FileReader fr = new FileReader(FICH_DEPOTS);  
        BufferedReader br = new BufferedReader (fr);
     
     this.nbreDepots = 0; // Réinitialisation
    
        String ligne1 = br.readLine();
    
        //première ligne (numéro et dates)
        while (ligne1 != null){
            String[]info1=ligne1.split(" : ");
            int num = Integer.parseInt(info1[0]);
            LocalDateTime dateD = LocalDateTime.parse(info1[1]);
            LocalDateTime dateR =null;
            if (info1.length>2){ //si le vêtement à déja été retiré
                dateR= LocalDateTime.parse(info1[2]);
            }
            
            
        // deuxième ligne (nom et tel) 
        String ligne2 = br.readLine();
        String[]info2=ligne2.split(" : ");
        String nomclient = info2[0];
        String tel =info2[1];
        Client cl = rechercher(nomclient,tel);
        
        
        //troisième ligne (prestation et prix)
        String ligne3 = br.readLine();
        if (ligne3==null)break;
        String[]info3=ligne3.split(" : ");
        char categorie=info3[0].charAt(0); //récupère la première lettre de la catégorie
        
        Prestation prest = null;
        double prix =0;
        
        if (info3.length==2){ // prestation standard (categorie : prix)
            prix=Double.parseDouble(info3[1]);
            prest=new PrestationStandard(categorie);
        }else if (info3.length==3){
            String rep = info3[1]; //prestation express (categorie : repassage : prix)
            if (rep.equalsIgnoreCase("true")|| rep.equalsIgnoreCase("false")){
                boolean repassage = Boolean.parseBoolean(rep);
                prix=Double.parseDouble(info3[2]);
                prest=new PrestationExpress(categorie,repassage);
        }else{
                // prestation intensive (categorie : typeTache : prix)
                int typeTache = Integer.parseInt(rep);
                prix=Double.parseDouble(info3[2]);
                prest=new PrestationIntensive(categorie,typeTache);       
            }
                
        }
        
        Depot dp = new Depot(num,cl,prest,prix,dateD);
        if(dateR!=null){ // le vêtement à déjà été retiré
            dp.DateR(dateR);
        }
        
            tabDepots[nbreDepots]=dp;
            nbreDepots++;
            ligne1 = br.readLine(); //lit la ligne 1 suivante pour faire tourner la boucle while
        
        }
    br.close();
    fr.close();
    }
}

