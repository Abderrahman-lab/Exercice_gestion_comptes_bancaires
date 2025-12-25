package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<BankAccount> bankAccounts = new ArrayList<BankAccount>();
        Scanner sc = new Scanner(System.in);
        System.out.println("====system de gestion de comptes bancaires====");

        System.out.println("===ajouter des comptes");
        CompteCourant compteCourant1 = new CompteCourant("1", 5000, "saidi", 200);
        CompteCourant compteCourant2 = new CompteCourant("2", 7000, "mouad", 200);
        CompteEpargne compteEpargne3 = new CompteEpargne("3", 5000, "saidi", 3);

        bankAccounts.add(compteCourant1);
        bankAccounts.add(compteCourant2);
        bankAccounts.add(compteEpargne3);

        afficherTousLesComptes(bankAccounts);

        System.out.println("==operation bancaires====");
        System.out.println("====depot====");
        compteCourant1.deposer(200);

        System.out.println("retrait");
        try{
            compteCourant2.retrait(200);
        }catch(FondInsuffisantsException e){
            System.out.println("erreur "+e.getMessage());
        }
        System.out.println("==retrait pour tester le decouvert==");
        try{
            compteCourant1.retrait(10000);
        }catch(FondInsuffisantsException e){
            System.out.println("erreur "+e.getMessage());
        }
        System.out.println("tester le retrait ");
        try {
            compteCourant1.retrait(10000.0);
        } catch (FondInsuffisantsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("==Transfer ===");
        try {
            compteCourant2.transfer(3000,compteCourant1);
        }catch (FondInsuffisantsException |AccountNotFoundException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("==Transfer vers un compte inexistant===");
        try {
            compteEpargne3.transfer(100,null);
        }catch (AccountNotFoundException | FondInsuffisantsException e){
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("==calcule taux interet==");
        compteEpargne3.calculeTauxInteret();
        System.out.println("==affichage des comptes==");
        afficherTousLesComptes(bankAccounts);
        sc.close();
    }
    private static void afficherTousLesComptes(ArrayList<BankAccount> bankAccounts){
        System.out.println("Liste des comptes: ("+ bankAccounts.size()+") :");
        for (BankAccount bankAccount : bankAccounts){
            System.out.println(" - "+bankAccount);
        }
    }


    }