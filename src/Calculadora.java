import java.util.Scanner;
public class Calculadora {

    static String aluno;
    static double[] notas = new double[3];
    static double[] pesos = new double[3];
    static double resultado;

   public static void Aluno(){
       Scanner scanner = new Scanner(System.in);
        System.out.println("Nome do Aluno:");
        aluno = scanner.nextLine();

   }
   public static void SolicitarNotas(){
       Aluno();
       Scanner scanner = new Scanner(System.in);
       System.out.println("Nota 1:");
       notas[0] = scanner.nextDouble();
       System.out.println("Nota 2:");
       notas[1] = scanner.nextDouble();
       System.out.println("Nota 3:");
       notas[2] = scanner.nextDouble();

   }
   public static void SolicitarPesos(){
       SolicitarNotas();
       Scanner scanner = new Scanner(System.in);
       System.out.println("Peso 1:");
       pesos[0] = scanner.nextDouble();
       System.out.println("Peso 2:");
       pesos[1] = scanner.nextDouble();
       System.out.println("Peso 3:");
       pesos[2] = scanner.nextDouble();

   }
   public static void Calcular(){
       SolicitarPesos();
       double somaNotasPesos = (notas[0] * pesos[0]) + (notas[1] * pesos[1]) + (notas[2] * pesos[2]);
       double somaPesos = pesos[0] + pesos[1] + pesos[2];
       resultado =somaNotasPesos / somaPesos;
   }
   public static void exibirResultado(){
       Calcular();
       System.out.println("---Resultado---");
       System.out.println("Aluno: " + aluno);
       System.out.println("Média Ponderada:" + String.format("%.2f", resultado));
   }
}
