
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Part3_Pipe {

    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Sistema operatiu detectat: " + SO.nomSO());

        // 1 procés: llistar fitxers, executat dins ./src
        ProcessBuilder pb1 = new ProcessBuilder(SO.llistarFitxers());
        pb1.directory(new File("./src"));

        // 2 procés: filtrar les línies que contenen ".java"
        ProcessBuilder pb2 = new ProcessBuilder(SO.filtrar(".java"));

        System.out.println("=== Fitxers .java trobats ===");

        // creem pipeline 
        List<Process> pipeline = ProcessBuilder.startPipeline(List.of(pb1, pb2));

        // últim procés de la llista
        Process ultim = pipeline.get(pipeline.size() - 1);

        // llegim la sortida de l'últim procés línia a línia
        BufferedReader reader = new BufferedReader(new InputStreamReader(ultim.getInputStream(), StandardCharsets.UTF_8));
        String linia;
        while ((linia = reader.readLine()) != null) {
            System.out.println(linia);
        }

        // Esperem que TOTS els processos acabin
        for (Process p : pipeline) {
            p.waitFor();
        }

        System.out.println("\nPipeline completat.");
    }
}
