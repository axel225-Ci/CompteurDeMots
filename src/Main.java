import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String fileName = "test.txt";
        File file = new File(fileName);

        int totalWords = 0;

        try {
            Scanner scanner = new Scanner(file);

            System.out.println("Début de l'analyse du fichier...");

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                if (!line.trim().isEmpty()) {

                    String[] words = line.trim().split(" ");

                    totalWords += words.length;
                }
            }

            System.out.println("Analyse terminée.");
            System.out.println("Nombre total de mots dans le fichier : " + totalWords);

            scanner.close();

        } catch (FileNotFoundException e) {
            System.err.println("Erreur : Le fichier '" + fileName + "' est introuvable.");
            System.out.println("Assurez-vous de créer un fichier nommé 'test.txt' à la racine du projet.");
        }
    }
}