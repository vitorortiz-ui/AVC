
package util;

import java.io.FileWriter;
import java.util.List;

public class CSVExporter {

   public static void exportar(List<String> ranking) {
    try {
        FileWriter writer = new FileWriter("ranking.csv");
        writer.write("Jogador,Pontuacao,Kills,BossesDerrotados\n");

        for (String linha : ranking) {
            String[] partes = linha.split("\\|");
            writer.write(String.join(",", partes) + "\n");
        }

        writer.close();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}