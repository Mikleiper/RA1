import java.io.*;
import java.nio.charset.StandardCharsets;

public class Part1_LlegirSortida {

    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Sistema operatiu detectat: " + SO.nomSO());

        ProcessBuilder pb = new ProcessBuilder(SO.llistarFitxers());   // creem un processBuild
        pb.redirectErrorStream(true);             // unir stderr a stdout
        Process p = pb.start();                                       // llançar el procés

        System.out.println("=== Contingut del directori ===");

        BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8)); // obtenim l'InputStream del procés fill
        String linia;
        while ((linia = reader.readLine()) != null) {       // llegir línia a línia
            System.out.println(linia);
        }

        int codi = p.waitFor();                            // esperar i obtenir codi
        System.out.println("\nEl procés ha acabat amb codi: " + codi);
    }
}
