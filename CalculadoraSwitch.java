//public class EstruturaSwitch { // Cria a classe principal

    //public static void main(String[] args) { // Método principal do programa

        // ORDENAR, DEFINO UM VALOR PARA VALIDAR E APARECE NO COMANDO
        //int diaSemana = 7; // Declara uma variável inteira e atribui o valor 7

        //switch(diaSemana) { // Inicia a estrutura switch para verificar o valor da variável

            //case 0: // Caso o valor seja 0
               // System.out.println("Domingo"); // Exibe Domingo

            //case 1: // Caso o valor seja 1
                //System.out.println("Segunda"); // Exibe Segunda

            //case 2: // Caso o valor seja 2
                //System.out.println("Terça"); // Exibe Terça

           // case 3: // Caso o valor seja 3
                //System.out.println("Quarta"); // Exibe Quarta

            //case 4: // Caso o valor seja 4
                //System.out.println("Quinta"); // Exibe Quinta

            //case 5: // Caso o valor seja 5
               // System.out.println("Sexta"); // Exibe Sexta

          //  case 6: // Caso o valor seja 6
                //System.out.println("Sabado"); // Exibe Sábado
                //break; // Interrompe a execução do switch

           //default: // Validação, caso passar do limite de seleção
                //System.out.println("Não é um dia da semana, por favor, selecione de 0 a 6"); // Exibe mensagem de erro
        //}
   // }
//}

//Crie um programa chamado DiasDaSemana que:
//1. Declare uma variável int dia = 3.
//2. Utilize switch para verificar o número.
//3. Utilize os seguintes casos:
   //- case 1: Domingo
   //- case 2: Segunda-feira
   //- case 3: Terça-feira
   //- case 4: Quarta-feira
   //- case 5: Quinta-feira
   //- case 6: Sexta-feira
   //- case 7: Sábado
//4. Utilize break para interromper cada caso.
//5. Utilize default para exibir: "Dia inválido!".
 
//public class DiasDaSemana {
    //public static void main(String[] args) {
        //int dia = 8; // Variavel e valor

        //switch(dia) { //Inicio da estutura switch
        
        //case 1 : 
           //System.out.println("Domingo");
           //break;
        //case 2 : 
           //System.out.println("Segunda");
           //break;        
        //case 3 : 
           //System.out.println("Terca");
           //break;
        //case 4 : 
           //System.out.println("Quarta");
           //break;
        //case 5 : 
           //System.out.println("Quinta");
           //break;
        //case 6 : 
           //System.out.println("Sexta");
           //break;
        //case 7 : 
           //System.out.println("Sabado");
           //break; // INTERROMPE A EXECUÇÃO DO CASE
        
       //default: // VALIDAÇÃO, CASO PASSE DO LIMITE
            //System.out.println("Dia inválido!!");   


        //}
    //}
//} 

//EXERCICIO 2 = CALCULADORA SWITCH
//Declare duas variáveis inteiras:
//- numero1 = 10
//- numero2 = 5
//Declare uma variável operacao = 1
//Utilize switch para escolher a operação:
//- case 1: Soma.
//- case 2: Subtração.
//- case 3: Multiplicação.
//- case 4: Divisão.
//Exiba o resultado da operação escolhida.
//Utilize break em cada caso
//Utilize default para exibir: "Operação inválida!".

public class CalculadoraSwitch { 
   public static void main(String[] args) {
       int valor1 = 10; 
       int valor2 = 5; //variavel e valor selecionado

       int operacao = 4; //variavel de operação e valor

       switch (operacao) { //inicio da estrutura switch
       
       case 1: 
         System.out.println("Soma" + (valor1 + valor2)); //caso e calculo
         break; //interrompe a execução do case
       case 2: 
         System.out.println("Subtracao" + (valor1 - valor2));
         break;
       case 3: 
         System.out.println("Multiplicacao" + (valor1 * valor2));
         break;
       case 4: 
         System.out.println("Divisao" + (valor1 / valor2));
         break;

       default: 
         System.out.println("Operação inválida!");   

       }
   }
}