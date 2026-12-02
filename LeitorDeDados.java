import java.util.Scanner; //Import proprio do java 
   
    public class LeitorDeDados {
    public static void main(String[] args) {
        Scanner leitor = new Scanner (System.in); //Leitor para entrada de dados

        System.out.println("Digite o seu nome: ");
        String nome = leitor.nextLine(); //Receberá o nome



        System.out.println("Digite sua idade");
        int idade = leitor.nextInt();


        System.out.println("Olá, seu nome é: " + nome + "Sua idade é: " + idade);
    }


}