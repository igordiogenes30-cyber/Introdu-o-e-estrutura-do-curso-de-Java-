//public class EstruturaArray {
    //public static void main(String[] args) {
        // Coletar dados em uma variável
        //String[] valores = new String[5]; // conjunto de valor
        //int[] valoresNumericos = new int[2];

        // 0,1,2,3,4
        //String[] nomes = {"Pedro", "Leif", "Brian", "Alex"};
        //valoresNumericos[0] = 0;
        //valoresNumericos[1] = 1;
        //valores[0] = "a";
        //valores[1] = "b";
        //valores[2] = "c";
        //valores[3] = "d";
        //valores[4] = "e";

        //System.out.println(nomes[0]);
    //}
//}

public class CadastrodeNotas {
    public static void main(String[] args) {
        int[] notas = new int[3]; // Array de inteiros com 3 posições (índices 0, 1 e 2)

        notas[0] = 8; // Primeira posição
        notas[1] = 7; // Segunda posição
        notas[2] = 10; // Terceira posição (última)

        System.out.println("Primeira nota (índice 0): " + notas[0]);
        System.out.println("Última nota (índice 2): " + notas[2]);
    }
}