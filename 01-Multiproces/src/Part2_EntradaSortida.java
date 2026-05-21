
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Part2_EntradaSortida {

    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Sistema operatiu detectat: " + SO.nomSO());

        ProcessBuilder pb = new ProcessBuilder(SO.ordenar());
        pb.redirectErrorStream(true);
        Process p = pb.start();

        String[] fruites = {"plàtan", "poma", "albergínia", "cireres", "maduixa"};

        // Obtenim l'OutputStream per escriure al stdin del fill
        OutputStream os = p.getOutputStream();
        PrintWriter writer = new PrintWriter(new OutputStreamWriter(os, StandardCharsets.UTF_8), true);

        System.out.println("Enviem al procés 'sort':");
        for (String fruita : fruites) {
            System.out.println("  -> " + fruita);
            writer.println(fruita);
        }
        writer.close();

        // --- LLEGIM la resposta de sort ---
        System.out.println("\nResposta del procés 'sort' (ordenat):");
        BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8));  // (G) stream de sortida del fill
        String linia;
        while ((linia = reader.readLine()) != null) {
            System.out.println("  <- " + linia);
        }

        int codi = p.waitFor();
        System.out.println("\nCodi de retorn: " + codi);

    }
}
