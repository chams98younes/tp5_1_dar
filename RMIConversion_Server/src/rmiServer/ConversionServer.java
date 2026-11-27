package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.ConversionImpl;

public class ConversionServer {
    public static void main(String[] args) {
        try {
            // i. Activer l'annuaire RMIRegistry
            LocateRegistry.createRegistry(1099);
            // ii. Créer une instance de ConversionImpl
            ConversionImpl od = new ConversionImpl();
            // iii. Publier la référence dans l'annuaire
            Naming.rebind("rmi://localhost:1099/Conversion", od);
            System.out.println("Serveur de conversion prêt : " + od);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
