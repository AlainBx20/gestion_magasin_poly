package tn.tuniprob.gestionmagasin.Entite;

import java.sql.SQLOutput;

public class Magasin {

    private int identifiant;
    private String nom;
    private String adresse;

    private final int CAPACITE=50;
    private Produit [] tabprod=new Produit [CAPACITE];
    private int comp;

    private static int CAPACITE_EMPLOYE=20;
    public Employee [] employes=new Employee [CAPACITE_EMPLOYE];
    public int nbEmployes;

    private int id;
    private  static int totalproduit;
    public Magasin(){

    }

    public Magasin(int identifiant, String nom, String adresse){
        this.identifiant=identifiant;
        this.nom=nom;
        this.adresse=adresse;

    }

    public static int getTotalproduit() {
        return totalproduit;
    }

    public void ajouterEmploye(Employee e) {
        if (nbEmployes < CAPACITE_EMPLOYE) {
            employes[nbEmployes] = e;
            nbEmployes++;
            System.out.println("Employé ajouté");
        } else {
            System.out.println("Magasin plein d'employés");
        }
    }

    public void ajouter(Produit p){

if(comp<CAPACITE) {
    if(chercher(p)==false){
    tabprod[comp] = p;
    comp++;
    totalproduit++;
    System.out.println("ajouter avec produit " + comp);
}else {
        System.out.println("Produit existe");}
}
    else {
    System.out.println("Magasin plein");
}
    }

    public boolean chercher(Produit p){
        for(int i=0;i<comp;i++) {
            if(p.comparer(tabprod[i]) ){
                return true;
            }}
            return false;

    }
    public void afficher(){
        System.out.println("identifiant : " + identifiant);
        System.out.println("nom : " + nom);
        System.out.println("adresse : " + adresse);
        System.out.println("Produits:");
        for(int i=0;i<comp;i++) {
            System.out.println(tabprod[i]);
        }
        System.out.println("Employés:");
        for(int i=0;i<nbEmployes;i++) {
            System.out.println(employes[i]);
        }
    }









    @Override
    public String toString() {
        String s="L'ensemble des produits\n";
        for(int i=0;i<comp;i++) {
            s+=tabprod[i]+"\n";
        }
        s+="L'ensemble des employés\n";
        for(int i=0;i<nbEmployes;i++) {
            s+=employes[i]+"\n";
        }
        return "identifiant :"+identifiant+" nom :"+nom+" adresse :"+adresse+"\n"+s;

    }


    public Magasin plusProduit(Magasin m){

        if(this.comp<m.comp){
            return m;
        }
        else{
            return this;
        }

    }
    public  static Magasin plusProduit(Magasin m1,Magasin m2){
        if(m1.comp<m2.comp){
            return m2;
        }
        else{
            return m1;
        }
    }
}
