package org.example;

public class CompteCourant extends BankAccount{
    private double decouvert;
    public CompteCourant(String numeroCompte,double solde,String nomTitulaire,double decouvert) {
        super(numeroCompte,solde,nomTitulaire);
        this.decouvert = decouvert;
    }
    @Override
    public void retrait(double montant) throws FondInsuffisantsException {
        if (montant <= 0) {
            System.out.println("montant doit etre positif");
        }
        if (this.balance- montant>= -this.decouvert) {
            this.balance-= montant;
            System.out.println("retrait de montant"+ montant+" $ effectuer sur le compte courant. votre nouveau solde est : "+this.balance);

        }else  {
            throw new FondInsuffisantsException("Decouvert autoisé est depasser");
        }
    }
    public double getDecouvert() {
        return this.decouvert;
    }

    @Override
    public String toString() {
        return "CompteCourant{" +
                "decouvert=" + decouvert +
                '}';
    }

}
