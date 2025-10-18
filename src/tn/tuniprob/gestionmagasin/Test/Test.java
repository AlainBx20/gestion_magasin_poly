package tn.tuniprob.gestionmagasin.Test;

import tn.tuniprob.gestionmagasin.Entite.*;

import java.util.Date;

public class Test {

    public static void main(String[] args) {
        // 1. Créer deux magasins
        Magasin m1 = new Magasin(1, "Carrefour", "Centre-Ville");
        Magasin m2 = new Magasin(2, "Monoprix", "Menzah 6");

        // 2. Créer les employés
        // Pour m1: 2 caissiers, 1 vendeur, 1 responsable
        Caissier c1 = new Caissier(1, "Ali", "Tunis", 200, 1);
        Caissier c2 = new Caissier(2, "Sara", "Tunis", 190, 2);
        Vendeur v1 = new Vendeur(3, "Mohamed", "Tunis", 160, 15.0);
        Responsable r1 = new Responsable(4, "Fatma", "Tunis", 170, 500.0);

        // Pour m2: 1 caissier, 3 vendeurs, 1 responsable
        Caissier c3 = new Caissier(5, "Ahmed", "Ariana", 185, 3);
        Vendeur v2 = new Vendeur(6, "Leila", "Ariana", 165, 20.0);
        Vendeur v3 = new Vendeur(7, "Karim", "Ariana", 175, 18.0);
        Vendeur v4 = new Vendeur(8, "Nadia", "Ariana", 155, 12.0);
        Responsable r2 = new Responsable(9, "Omar", "Ariana", 180, 600.0);

        // Ajouter employés aux magasins
        m1.ajouterEmploye(c1);
        m1.ajouterEmploye(c2);
        m1.ajouterEmploye(v1);
        m1.ajouterEmploye(r1);

        m2.ajouterEmploye(c3);
        m2.ajouterEmploye(v2);
        m2.ajouterEmploye(v3);
        m2.ajouterEmploye(v4);
        m2.ajouterEmploye(r2);

        // 3. Afficher les caractéristiques des employés créés
        System.out.println("Caractéristiques des employés:");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(v1);
        System.out.println(r1);
        System.out.println(c3);
        System.out.println(v2);
        System.out.println(v3);
        System.out.println(v4);
        System.out.println(r2);
        System.out.println("Remarque: Tous les employés ont des identifiants uniques, noms, adresses, nbr_heures, et attributs spécifiques.");

        // 4. Créer et ajouter quelques produits
        Produit p1 = new Produit(1024, "Delice", "Lait", 0.7f);
        Produit p2 = new Produit(3200, "Viatalait", "Yaourt", 1.5f);
        Produit p3 = new Produit(3250, "Sicam", "Tomate", 1.2f);
        Produit p4 = new Produit(4000, "Cristal", "Eau", 0.5f);
        Produit p5 = new Produit(5000, "Ferrero", "Chocolat", 3.0f);

        m1.ajouter(p1);
        m1.ajouter(p2);
        m2.ajouter(p3);
        m2.ajouter(p4);
        m2.ajouter(p5);

        // 5. Afficher tous les détails de chaque magasin
        System.out.println("\nDétails du magasin 1:");
        m1.afficher();
        System.out.println("\nDétails du magasin 2:");
        m2.afficher();


        // employees avec to string


        for (int i = 0; i < m1.nbEmployes; i++) {
            System.out.println(m1.employes[i].toString());
        }
        for (int i = 0; i < m2.nbEmployes; i++) {
            System.out.println(m2.employes[i].toString());
        }

//Afficher la prime de tous les responsables dans le magasin

        System.out.println("\nPrimes des responsables:");
        for (int i = 0; i < m1.nbEmployes; i++) {
            if (m1.employes[i] instanceof Responsable) {
                Responsable res = (Responsable) m1.employes[i];
                System.out.println(res.getNom() + ": " + res.getPrime() + " DT");
            }
        }


        //Afficher le nombre des employés par type
        System.out.println("\nNombre des employés par type dans le magasin 1:");
        int countCaissiersM1 = 0;
        int countVendeursM1 = 0;
        int countResponsablesM1 = 0;
        for (int i = 0; i < m1.nbEmployes; i++) {
            if (m1.employes[i] instanceof Caissier) {
                countCaissiersM1++;
            } else if (m1.employes[i] instanceof Vendeur) {
                countVendeursM1++;
            } else if (m1.employes[i] instanceof Responsable) {
                countResponsablesM1++;
            }
        }
        System.out.println("Caissiers: " + countCaissiersM1);
        System.out.println("Vendeurs: " + countVendeursM1);
        System.out.println("Responsables: " + countResponsablesM1);



        // comparer deux employés avec methode equals
        System.out.println("\nComparaison entre deux employés:");
        Employee emp1 = m1.employes[0]; // Premier employé du magasin 1
        Employee emp2 = m2.employes[0]; // Premier employé du magasin 2
        if (emp1.equals(emp2)) {
            System.out.println("Les employés sont égaux.");
        } else {
            System.out.println("Les employés ne sont pas égaux.");
        }





        // 6. Calculer et afficher les salaires
        System.out.println("\nSalaires des employés:");
        System.out.println("Magasin 1:");
        for (int i = 0; i < m1.nbEmployes; i++) {
            Employee e = m1.employes[i];
            System.out.println(e.getNom() + ": " + e.calculerSalaire() + " DT");
        }
        System.out.println("Magasin 2:");
        for (int i = 0; i < m2.nbEmployes; i++) {
            Employee e = m2.employes[i];
            System.out.println(e.getNom() + ": " + e.calculerSalaire() + " DT");
        }

    }



}

