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
public class Client {
// Attributs
    private String nom; //nom du client
    private String tel; //numéro de téléphone
    private String email; //adresse mail
    private Scanner sc;
    
//Constructeurs
    public Client (String nom, String tel){ //constructeur qui permet de créer un client en donnant un nom et un numéro de tel
       /* sc=new Scanner (System.in);
        System.out.println("Quel est votre nom ?");
        this.nom = sc.nextLine(); 
        System.out.println("Quel est votre numéro de téléphone ?");
        this.tel = sc.nextLine();*/
       this.nom=nom;
       this.tel=tel;
    } 
    
    public Client (String nom, String tel, String email){ //constructeur qui permet de créer un client en donnant en plus une adresse électronique, lorsqu’elle est renseignée
        /*sc=new Scanner (System.in);
        System.out.println("Quel est votre nom ?");
        this.nom = sc.nextLine(); 
        System.out.println("Quel est votre numéro de téléphone ?");
        this.tel = sc.nextLine();
        System.out.println("Quell est votre adresse mail ?");
        this.email = sc.nextLine();*/
        this.nom=nom;
        this.tel=tel;
        this.email=email;
    } 
    
    @Override
    public String toString(){
    return "Client : "+this.nom+", téléphone : "+this.tel;
    }
    
    //méthode qui permet de comparer deux clients
    public boolean placerApres (Client autre){ 
        int compNom = this.nom.compareTo(autre.nom);
        if (compNom>0){
            return true;
        }else if (compNom == 0){
            return this.tel.compareTo(autre.tel)>0;
        }
        return false;
    }
    
    public boolean Egal (String nom,String tel){
        return this.nom.equals(nom)&& this.tel.equals(tel);
    }
}
