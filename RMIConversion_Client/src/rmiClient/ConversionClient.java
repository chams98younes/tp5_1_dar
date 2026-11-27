package rmiClient;

import java.rmi.Naming;

import rmiService.IConversion;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            // Chercher la référence de l'objet distant dans l'annuaire
            IConversion stub = (IConversion) Naming.lookup("rmi://localhost:1099/Conversion");
            // Invoquer la méthode distante
            double res = stub.convertirMontant(500);
            System.out.println("500 EUR = " + res + " TND");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
