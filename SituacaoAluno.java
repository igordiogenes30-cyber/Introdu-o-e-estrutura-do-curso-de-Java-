//public class Main { // Cria a classe principal

   //public static void main(String[] args) { // Método principal do programa

       //int idade = 12; // Declara uma variável inteira e atribui o valor 12

       // SE
      // if(idade == 18) { // Verifica se a idade é exatamente igual a 18
            //System.out.println("Executa tudo que ta dentro do bloco"); // Executa se a condição for verdadeira

      // }if(idade == 17) { // Verifica se a idade é exatamente igual a 17
            //System.out.println("Voce está proximo de fazer 18 anos"); // Exibe a mensagem se for verdadeira

       //}if(idade <= 9) { // Verifica se a idade é menor ou igual a 9
            //System.out.println("Voce é menor de idade"); // Exibe a mensagem se a condição for verdadeira

       // ENTÃO
       //}else { // Executa este bloco se a condição do último if for falsa
             //System.out.println("Se for falsa, irá cair aqui nesse bloco"); // Exibe a mensagem do else
       //}
   //}

//}


//Exercício 1 — Maioridade
//Crie um programa chamado VerificarIdade que:
//1. Declare uma variável chamada idade.
//2. Atribua uma idade a ela.
//3. Utilize if para verificar se a pessoa tem 18 anos ou mais.
//4. Se tiver, exiba: "Você é maior de idade".
//5. Caso contrário, exiba: "Você é menor de idade".

//public class Maioridade {
   //public static void main(String[] args) {
       //int idade = 12; 

       //if (idade >= 18) { //Idade é maior ou igual a 18 anos
            //System.out.println("Voce é maior de idade");
       //}else{
            //System.out.println("Voce é menor de idade");      
       //}
   //}

//}

//Exercício 2 — Aprovação do aluno
//Crie um programa chamado SituacaoAluno que:
//1. Declare uma variável chamada nota.
//2. Atribua uma nota entre 0 e 10.
//3. Se a nota for maior ou igual a 7, exiba: "Aluno aprovado".
//4. Se a nota for menor que 7, exiba: "Aluno reprovado".
//5. Se a nota for igual a 10, exiba também: "Parabéns, nota máxima!".

public class SituacaoAluno {
     public static void main (String [] args) {
          double nota = 5.00;

          if (nota >=  7.00 ) {
               System.out.println("Aluno Aprovado!");    
          }if (nota < 7.00) {
               System.out.println("Aluno Reprovado!"); 
          }if (nota == 10 ){
               System.out.println("Parabéns, voce tirou nota máxima!");
          }  

     }
}