package ma.ocp.model;

import java.time.LocalDate;

public class Employe {
    private Integer id;
    private String nom;
    private int age;
    private LocalDate dateEntree;
    private String typeEmploye; // Vendeur / Producteur
    private double valeur;
    private double salaire;
    private boolean aRisque;

    public Employe(Integer id, String nom, int age, LocalDate dateEntree,
                   String typeEmploye, double valeur, double salaire, boolean aRisque) {
        this.id = id;
        this.nom = nom;
        this.age = age;
        this.dateEntree = dateEntree;
        this.typeEmploye = typeEmploye;
        this.valeur = valeur;
        this.salaire = salaire;
        this.aRisque = aRisque;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public LocalDate getDateEntree() { return dateEntree; }
    public void setDateEntree(LocalDate dateEntree) { this.dateEntree = dateEntree; }

    public String getTypeEmploye() { return typeEmploye; }
    public void setTypeEmploye(String typeEmploye) { this.typeEmploye = typeEmploye; }

    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }

    public double getSalaire() { return salaire; }
    public void setSalaire(double salaire) { this.salaire = salaire; }

    public boolean isARisque() { return aRisque; }
    public void setARisque(boolean aRisque) { this.aRisque = aRisque; }
}
