//public class EstruturaFor {
    //public static void main(String[] args) {
       // Define tudo no For: variável, condição e incremento.
       //for (int contador = 0; contador <= 10; contador++) {
            // Exibe o número atual do contador no console.
            //System.err.println("O numero atual do contador é: " + contador);
       //}
       // O laço termina quando o contador chega a 11,
       // pois a condição contador <= 10 deixa de ser verdadeira.
    //}
//}
//EXERCICIO 1 - TABUADA DO 5
//Declare uma variável int numero = 5.
//Utilize o laço for com uma variável contador que vá de 0 até 10, aumentando de 1 em 1.
//Calcule a multiplicação entre numero e contador dentro do laço.
//Exiba o resultado formatado na tela a cada repetição (ex: "5 x 0 = 0").
public class TabuadadoCinco {
    public static void main(String[] args) {
        int numero = 5; // Declarada antes do laço

        for (int contador = 0; contador <= 10; contador++) { // inicialização; condição; incremento
            System.out.println(numero + " x " + contador + " = " + (numero * contador));  // saida
        }
    }
}