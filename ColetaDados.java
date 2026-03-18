import java.util.Scanner;
public class ColetaDados {
    public static void main(String[] args) {
    Scanner leitor = new Scanner (System.in);
    
    System.out.println("Cadastro de viajantes");
    System.out.println ("Digite o seu nome;");
    String nome = leitor.nextLine ();
    System.out.println ("Nome:" + nome);
    
    System.out.println("Digite sua idade:");
    int idade = leitor.nextInt ();
    System.out.println("Idade:" + idade);
     
     leitor.close();


    }
}