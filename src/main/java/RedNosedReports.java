import java.io.*;
import java.util.*;

public class RedNosedReports {

    private String fileName;
    private BufferedReader fileReader;

    public RedNosedReports(String fileName) {
        this.fileName = fileName;
        this.fileReader = null;
    }

    public static void main(String[] args) {
        RedNosedReports analyzer = new RedNosedReports("data.csv");
        analyzer.analyzeReports();
    }

    // Les deux fonctions d'ouverture et fermeture du fichiers : (to prevent data leaks)
    private void openFile()  {
        try {
            this.fileReader = new BufferedReader(new FileReader(this.fileName));
        } catch (FileNotFoundException e) {
            System.out.println("Ligne 23 : Could't read file !");
            e.printStackTrace();
        }
    }

    private void closeFile() {
        if (this.fileReader != null) {
            try {
                this.fileReader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Lecture du fichier des données et sépération de chaque rapport.
    public void analyzeReports() {
        int safeCount = 0;

        try {
            openFile();
            String line;

            while ((line = this.fileReader.readLine()) != null) {
                String[] parts = line.trim().split("\\s");

                int[] levels = Arrays.stream(parts)
                        .mapToInt(Integer::parseInt)
                        .toArray();

                if (isSafe(levels)) {
                    safeCount++;
                }
            }

            System.out.println("Nombre des rapport \"Safe\" : " + safeCount);

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            closeFile();
        }
    }

    /*
    Safe => {
        tout les niveaux d'un rapport sont Desc par 1 ou 2 ou 3.
        tout les niveaux d'un rapport sont Asc par 1, 2 ou 3.
    }
    */

    // Fonction de traitement Rapport par rapport
    private static boolean isSafe(int[] levels) {

        if (levels.length < 2) return true;

        // Déterminer si le rapport est croissante ou décroissante
        boolean isIncreasing = levels[1] > levels[0];
        boolean isDecreasing = levels[1] < levels[0];

        // Si les deux premiers niveaux sont égaux, c'est unsafe
        if (levels[0] == levels[1]) return false;

        // Traitement des paires adjacentes
        for (int i = 1; i < levels.length; i++) {
            int difference = levels[i] - levels[i - 1];
            int absoluteDifference = Math.abs(difference);

            if (absoluteDifference < 1 || absoluteDifference > 3) return false;

            // S'assurer que tout les niveaux sont décroissant/croissant
            if (isIncreasing && difference <= 0) return false;
            if (isDecreasing && difference >= 0) return false;
        }

        return true;
    }
}