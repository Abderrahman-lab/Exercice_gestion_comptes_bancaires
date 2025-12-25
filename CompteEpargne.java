package org.example;

public class CompteEpargne extends BankAccount{
    private double tauxInteret;
    public CompteEpargne(String numeroCompte, double solde, String nomTitulaire, double tauxInteret) {
        super(numeroCompte,solde,nomTitulaire);
        this.tauxInteret = tauxInteret;
    }
    public double gettauxInteret() {
        return this.tauxInteret;
    }
    public void calculeTauxInteret(){
        double tauxInteret = this.balance*(this.tauxInteret/100);
        this.balance+=tauxInteret;
        System.out.println("Intert de "+tauxInteret+" ajoute à votre compte votre solde devenue:"+this.balance+" $");
    }
    @Override
    public String toString() {
        return "CompteEpargne{" +
                "tauxInteret=" + tauxInteret +
                '}';
    }
}
