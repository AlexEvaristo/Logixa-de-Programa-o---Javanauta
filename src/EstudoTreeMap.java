import java.util.Map;
import java.util.TreeMap;

public class EstudoTreeMap {
    public static void main(String[] args) {
        TreeMap<String, Double> notasAlunos = new TreeMap<>();

        notasAlunos.put("Alice", 10.5);
        notasAlunos.put("Mateus", 8.0);
        notasAlunos.put("Maria", 9.9);

        //FOR COM EntrySet
        for (Map.Entry<String, Double> nota : notasAlunos.entrySet()) {
            String nome = nota.getKey();
            double valorNota = nota.getValue();

            System.out.println("O nome do aluno é: " + nome + " , e a nota dele é: " + valorNota);
        }

        System.out.println("Primeira chave: " + notasAlunos.firstKey());

        System.out.println("Primeira chave: " + notasAlunos.lastKey());
    }
}
