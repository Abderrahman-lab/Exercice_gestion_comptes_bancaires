package org.example;

import lombok.Getter;
import lombok.Setter;
@Getter @Setter
public abstract class BankAccount {
    protected String numeroCompte;
    protected double balance;
    protected String nomTitulaire;

    public BankAccount(String numeroCompte, double balance, String nomTitulaire) {
        this.numeroCompte = numeroCompte;
        this.balance = balance;
        this.nomTitulaire = nomTitulaire;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            this.balance += montant;
            System.out.println("Depot de " + montant + " $ Nouveau solde : " + this.balance + " $");
        } else {
            System.out.println("montant doit etre positif");
        }
    }

    public void retrait(double montant) throws FondInsuffisantsException {
        if (montant <= 0) {
            System.out.println("montant doit etre positif");
            return;
        }
        if (this.balance >= montant) {
            this.balance -= montant;
            System.out.println("Retrait de montant " + montant + " $ effectue avec succes, nouveau solde : " + this.balance + " $");
        } else {
            throw new FondInsuffisantsException("Votre fond est insuffisant. Solde actuel : " + this.balance + " $, montant demande : " + montant + " $");
        }
    }

    public void afficheSolde() {
        System.out.println(this.numeroCompte + " as " + this.balance + " $");
    }

    public void transfer(double montant, BankAccount destination) throws AccountNotFoundException, FondInsuffisantsException {
        if (destination == null) {
            throw new AccountNotFoundException("Compte Introuvable");
        }
        if (montant <= 0) {
            System.out.println("montant doit etre positif");
            return;
        }
        this.retrait(montant);
        destination.deposer(montant);
        System.out.println("Transfer de montant " + montant + " $ vers le compte " + destination.getNumeroCompte());
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " N°" + numeroCompte +
                " - " + nomTitulaire + " - Solde : " + balance + " $";
    }

}
