import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GameScoreBoard{
        
        Map<String, List<Integer>> partidas = new HashMap<>();

        public GameScoreBoard(){
            partidas.put("Ana",List.of(10,15,20));
            partidas.put("Banana",List.of(20,15,15));
            partidas.put("Bacana",List.of(5,15,20));
        }
        public double calcularMedia(String jogador) {
            List<Integer> pontos = partidas.get(jogador);
            double media = pontos.stream()
            .mapToDouble(Integer::doubleValue)
            .average()
            .orElse(0.0);
            return media;

        }
        public String calcularRanking(){
            Set<String> nomes = partidas.keySet();
            List<ResultadoJogador> resultados = new ArrayList<>();
            //Ana,Banana,Bacana
                for (String nome : nomes) {
                double media = calcularMedia(nome);
                resultados.add(new ResultadoJogador(nome, media));

            }
            resultados.sort(Comparator.comparingDouble(ResultadoJogador::getMedia).reversed());
            String ranking ="";
                for (int i = 0; i < resultados.size(); i++) {
                    ResultadoJogador r = resultados.get(i);
                    // i é a posição (começando em 0)
                    // r.getNome() e r.getMedia() te dão os dados desse jogador
                    ranking += "" + (i+1) + "o - "  + r.getNome() + " - media:" + r.getMedia() + "\n";
        }
            return ranking;

}

        
}