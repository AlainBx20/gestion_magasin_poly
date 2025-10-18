package tn.tuniprob.gestionmagasin.Entite;

import java.util.Date;
public class Produit {
 private    int identifiant;
  private   String marque,libelle;
    private float prix;
  private   Date dateexp;

    public float getPrix() {
        return prix;
    }
    public void setPrix(float prix) {
        if(prix>0)
            this.prix = prix;
        else System.out.println("le prix doit être positif");
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Date getDateexp() {
        return dateexp;
    }

    public void setDateexp(Date dateexp) {
        this.dateexp = dateexp;
    }

    public Produit(int id, String m){
        identifiant=id;
    marque=m;}
    public Produit(String lib,int id){
        libelle=lib;
        identifiant=id;
    }

    public Produit (int id,String mar,String lib)
    {
        this.identifiant=id;
        this.marque=mar;
        this.libelle=lib;

    }

    public Produit(int id,String mar,String lib,float prix)
    {
        this.identifiant=id;
        this.marque=mar;
        this.libelle=lib;
        this.prix=prix;
    }
    public Produit(int id,String mar,String lib,float prix,Date date)
    {
        this.identifiant=id;
        this.marque=mar;
        this.libelle=lib;
        this.prix=prix;
        dateexp=date;
    }

   public Produit(){}


    public void afficher(){
        System.out.println("identifiant : "+identifiant+" marque :"+this.marque+" libelle :"+this.libelle+" prix :"+this.prix+" dateexp :"+this.dateexp);
    }

    public String toString(){
        return "identifiant : "+identifiant+" marque :"+this.marque+" libelle :"+this.libelle+" prix :"+this.prix+" Date exp:"+dateexp;
    }

    public boolean comparer (Produit p)
    {
        if(this.identifiant==p.identifiant&&libelle==p.libelle&&prix==p.prix)
        return true;
        else   return false;
    }
    public static boolean comparer (Produit p1,Produit p2)
    {
        if(p1.identifiant==p2.identifiant&&p1.libelle==p2.libelle&&p1.prix==p2.prix)
    return true;
        else   return false;
    }
}
