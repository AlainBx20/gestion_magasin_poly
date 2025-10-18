package tn.tuniprob.gestionmagasin.Entite;

public class Caissier extends Employee {
    private int numeroDeCaisse;

    public Caissier(int identifiant, String nom, String adresse, int nbr_heures, int numeroDeCaisse) {
        super(identifiant, nom, adresse, nbr_heures);
        this.numeroDeCaisse = numeroDeCaisse;
    }

    public int getNumeroDeCaisse() {
        return numeroDeCaisse;
    }

    public void setNumeroDeCaisse(int numeroDeCaisse) {
        this.numeroDeCaisse = numeroDeCaisse;
    }


    public double calculerSalaire() {
        double salaire = 0;
        if (nbr_heures <= 180) {
            salaire = nbr_heures * 5;
        } else {
            int heuresNormales = 180;
            int heuresSuppl = nbr_heures - 180;
            salaire = heuresNormales * 5 + heuresSuppl * 5 * 1.15;
        }
        return salaire;
    }


    public String toString() {
        return "Caissier{" +
                "identifiant=" + identifiant +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", nbr_heures=" + nbr_heures +
                ", numeroDeCaisse=" + numeroDeCaisse +
                '}';
    }
}
