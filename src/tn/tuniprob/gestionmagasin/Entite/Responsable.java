package tn.tuniprob.gestionmagasin.Entite;

public class Responsable extends Employee {
    private double prime;

    public Responsable(int identifiant, String nom, String adresse, int nbr_heures, double prime) {
        super(identifiant, nom, adresse, nbr_heures);
        this.prime = prime;
    }

    public double getPrime() {
        return prime;
    }

    public void setPrime(double prime) {
        this.prime = prime;
    }

    @Override
    public double calculerSalaire() {
        double salaire = 0;
        if (nbr_heures <= 160) {
            salaire = nbr_heures * 10 + prime;
        } else {
            int heuresNormales = 160;
            int heuresSuppl = nbr_heures - 160;
            salaire = (heuresNormales * 10 + heuresSuppl * 10 * 1.20) + prime;
        }
        return salaire;
    }

    @Override
    public String toString() {
        return "Responsable{" +
                "identifiant=" + identifiant +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", nbr_heures=" + nbr_heures +
                ", prime=" + prime +
                '}';
    }
}
