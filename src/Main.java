import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Chemin du fichier à lire (à adapter selon ton test)
        String fileName = "test.txt";
        File file = new File(fileName);

        int totalWords = 0;

        try {
            // 2. Utilisation du File Scanner pour lire le contenu
            Scanner scanner = new Scanner(file);

            System.out.println("Début de l'analyse du fichier...");

            // 3. Boucle qui lit chaque ligne
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                // On s'assure que la ligne n'est pas vide pour éviter les erreurs de comptage
                if (!line.trim().isEmpty()) {

                    // 4. Séparation de la chaîne en utilisant l'espace comme délimiteur
                    // Note : split(" ") crée un tableau de chaque mot
                    String[] words = line.trim().split(" ");

                    // 5. Addition du nombre de mots de cette ligne au total
                    // La longueur du tableau correspond au nombre de mots
                    totalWords += words.length;
                }
            }

            // 6. Affichage du résultat final
            System.out.println("Analyse terminée.");
            System.out.println("Nombre total de mots dans le fichier : " + totalWords);

            // Fermeture du scanner
            scanner.close();

        } catch (FileNotFoundException e) {
            // Gestion de l'erreur si le fichier n'existe pas
            System.err.println("Erreur : Le fichier '" + fileName + "' est introuvable.");
            System.out.println("Assurez-vous de créer un fichier nommé 'test.txt' à la racine du projet.");
        }
    }
}