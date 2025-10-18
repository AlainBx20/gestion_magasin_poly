package tn.tuniprob.gestionmagasin.Entite;

public abstract class Employee {
    protected int identifiant;
    protected String nom;
    protected String adresse;
    protected int nbr_heures;

    public Employee(int identifiant, String nom, String adresse, int nbr_heures) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.nbr_heures = nbr_heures;
    }

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getNbr_heures() {
        return nbr_heures;
    }

    public void setNbr_heures(int nbr_heures) {
        this.nbr_heures = nbr_heures;
    }

    public abstract double calculerSalaire();



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        if (identifiant != employee.identifiant) return false;
        if (nbr_heures != employee.nbr_heures) return false;
        if (!nom.equals(employee.nom)) return false;
        return adresse.equals(employee.adresse);
    }










    @Override
    public String toString() {
        return "Employee{" +
                "identifiant=" + identifiant +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", nbr_heures=" + nbr_heures +
                ", Salaire=" + calculerSalaire() +
                '}';
    }
}
