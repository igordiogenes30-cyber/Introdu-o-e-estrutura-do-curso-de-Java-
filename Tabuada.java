//public class EstruturaWhile { // Cria a classe principal do programa

    //public static void main(String[] args) { // Método principal, onde a execução começa

        //int contador = 0; // Declara uma variável inteira chamada contador e inicia com 0

        // Incremento de valor, tipo contagem

        //while (contador <= 10) { // Enquanto o contador for menor ou igual a 10, o bloco será executado

            //System.out.println("O numero atual do contador é: " + contador);
            // Exibe na tela o valor atual do contador

            //contador = contador + 1;
            // Incrementa o contador em 1 a cada repetição
            // Exemplo: 0, 1, 2, 3, 4... até chegar a 10

        //} // Finaliza o bloco while quando a condição se torna falsa

    //} // Finaliza o método main

//} // Finaliza a classe

//Exercício 1 — Contagem regressiva
//Crie um programa chamado ContagemRegressiva que:
//1. Declare uma variável int contador = 10.
//2. Utilize while para repetir enquanto o contador for maior ou igual a 0.
//3. Exiba o número atual na tela.
//4. Diminua o contador em 1 a cada repetição.
//5. Quando terminar, exiba: "FIM!".

//public class ContagemRegressiva {

    //public static void main(String[] args) {
        //int contador = 10; // Variavel e inicia com 10
        //while (contador >= 0 ) { // Qnd for maior ou igual a zero, será executado
            //System.out.println("O numero atual é: " + contador); //Exibição
            
            //contador = contador - 1; //Incremento 1 em cada repetição (0,1,2,3..)
            //System.out.println("FIM!");
        //}
        
    //}
//}

//Crie um programa chamado Tabuada que:
//1. Declare uma variável int numero = 5.
//2. Declare uma variável int contador = 1.
//3. Utilize while para repetir enquanto o contador for menor ou igual a 10.
//4. Multiplique o número pelo contador.
//5. Exiba o resultado de cada multiplicação.
//6. Incremente o contador em 1 a cada repetição.

public class Tabuada {
    public static void main(String[] args) {
        int numero = 5;
        int contador = 1;

        while (contador <= 10) {
           System.out.println(numero + " x " + contador + " = " + (numero * contador));

        contador = contador + 1;
        }

    }
}