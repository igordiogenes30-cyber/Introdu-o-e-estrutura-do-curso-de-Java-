//import java.util.Scanner; // Importa a classe Scanner para receber dados do usuário

//public class SomarDadosDoLeitor { // Cria a classe principal do programa

    //public static void main(String[] args) { // Método principal, onde o programa começa
        //Scanner leitor = new Scanner(System.in); // Cria o Scanner para ler os dados digitados

        //System.out.println("Edite um valor para somar: "); // Solicita o primeiro valor
        //int valor1 = leitor.nextInt(); // Armazena o primeiro número inteiro

        //System.out.println("Edite outro valor para somar: "); // Solicita o segundo valor
        //int valor2 = leitor.nextInt(); // Armazena o segundo número inteiro

        //System.out.println("O resultado final da soma é : " + (valor1 + valor2)); // Soma os dois valores e mostra o resultado

        //System.out.println("Coloque um numero: "); // Solicita um número para subtração
        //int numero1 = leitor.nextInt(); // Armazena o primeiro número

        //System.out.println("Coloque outro numero: "); // Solicita outro número
        //int numero2 = leitor.nextInt(); // Armazena o segundo número

        //System.out.println("O resultado final da subtração é: " + (numero1 - numero2)); // Subtrai os números e mostra o resultado

    //}
//}

//EXERCICIO 1 - MULTIPLICAÇÃO 
//Solicite ao usuário o primeiro número.
//Solicite o segundo número.
//Multiplique os dois valores.
//Exiba o resultado na tela.

//import java.util.Scanner; //Importa o scanner

//public class Multiplicação { //Cria a classe principal
      //public static void main(String [] args) {  
        
         //Scanner multiplicação = new Scanner(System.in); //Cria o Scanner para ler dados digitados

         //System.out.println("Escolha o primeiro numero: "); //Solicita o primeiro valor (leitura)
         //int valor1 = multiplicação.nextInt();  //Armazena o numero INTEIRO

         //System.out.println("Escolha o segundo valor: "); //Solicita o segundo valor (leitura)
         //int valor2 = multiplicação.nextInt(); //Armazena o segundo valor INTEIRO

         //System.out.println("O resutaldo final é: " + (valor1 * valor2)); // conta final 

         
     //}    
//}

import java.util.Scanner;

public class calculadora {
    public static void main(String[] args) {
        Scanner calculadora = new Scanner (System.in);

        System.out.println ("Escolha o primeiro numero: ");
        int valor1 = calculadora.nextInt();

        System.out.println ("Escolha o segundo numero: ");
        int valor2 = calculadora.nextInt();
 
       
        System.out.println("Soma: " + (valor1 + valor2));
        System.out.println("Subtração: " + (valor1 - valor2));
        System.out.println("Multiplicação: " + (valor1 * valor2));
        System.out.println("Divisão: " + ( valor1 / valor2));
    }
     
}