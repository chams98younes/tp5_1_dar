# TP 5 – Activité 5-1 : Service de conversion de devise (Java RMI)

**Matière :** Développement d'Applications Réparties – LSI 3 – FSS 2026/2027
**Étudiant :** NomPrenom

## Structure
```
RMIConversion_Server/   (rmiService : IConversion, ConversionImpl ; rmiServer : ConversionServer)
RMIConversion_Client/   (rmiClient : ConversionClient)
conversionClient.jar    (contient uniquement IConversion)
```

## Cycle de vie du service
1. **Interface** `rmiService.IConversion` (étend `Remote`) : `double convertirMontant(double mt) throws RemoteException`.
2. **Implémentation** `rmiService.ConversionImpl` (étend `UnicastRemoteObject`) : montant × 3,4 (taux EUR → TND indicatif).
3. **Enregistrement** `rmiServer.ConversionServer` : `LocateRegistry.createRegistry(1099)`, création de l'instance, `Naming.rebind("rmi://localhost:1099/Conversion", obj)`.
4. **Invocation** `rmiClient.ConversionClient` : `Naming.lookup(...)` puis `convertirMontant(500)`.

Le jar `conversionClient.jar` ne contient que `IConversion.class` (sans `ConversionImpl`) et est ajouté au classpath du client.

## Exécution
Serveur :
```
Serveur de conversion prêt : ConversionImpl[UnicastServerRef [liveRef: [endpoint:[127.0.0.1:34281](local),...]]]
Appel de convertirMontant(500.0)
```
Client :
```
500 EUR = 1700.0 TND
```
> 📷 *Insérer ici vos captures d'écran (serveur lancé, client, export du jar, classpath).*

## Synthèse
Le serveur crée l'annuaire RMI, instancie l'objet distant et publie son stub. Le client ne connaît que l'interface (via le jar) : il récupère le stub dans l'annuaire et l'appel est transmis de façon transparente au serveur, qui calcule le résultat (500 € → 1700 TND).

## Ligne de commande
```bash
javac -d RMIConversion_Server/bin $(find RMIConversion_Server/src -name '*.java')
jar cf conversionClient.jar -C RMIConversion_Server/bin rmiService/IConversion.class
javac -cp conversionClient.jar -d RMIConversion_Client/bin $(find RMIConversion_Client/src -name '*.java')
java -cp RMIConversion_Server/bin rmiServer.ConversionServer                        # terminal 1
java -cp RMIConversion_Client/bin:conversionClient.jar rmiClient.ConversionClient   # terminal 2
```
(Sous Windows, remplacer `:` par `;`.)
