import java.util.Scanner;
public class Calculadora {

    String aluno;
    double[] notas = new double[3];
    double[] pesos = new double[3];
    double resultado;

   public void obterDadosAlunos(){
       Scanner scanner = new Scanner(System.in);
       System.out.print("Nome do(a) Aluno(a): ");
       aluno = scanner.nextLine();

   }
   public void solicitarNotas(){
       obterDadosAlunos();
       Scanner scanner = new Scanner(System.in);

       System.out.print("Nota 1:");
       notas[0] = scanner.nextDouble();

       System.out.print("Nota 2:");
       notas[1] = scanner.nextDouble();

       System.out.print("Nota 3:");
       notas[2] = scanner.nextDouble();

   }
   public void solicitarPesos(){
       solicitarNotas();
       Scanner scanner = new Scanner(System.in);

       System.out.print("Peso 1:");
       pesos[0] = scanner.nextDouble();

       System.out.print("Peso 2:");
       pesos[1] = scanner.nextDouble();

       System.out.print("Peso 3:");
       pesos[2] = scanner.nextDouble();

   }
   public void efetuarCalculo(){
       solicitarPesos();
       double somaNotasPesos = (notas[0] * pesos[0]) + (notas[1] * pesos[1]) + (notas[2] * pesos[2]);
       double somaPesos = pesos[0] + pesos[1] + pesos[2];
       resultado = somaNotasPesos / somaPesos;
   }
   public void exibirResultado(){
       efetuarCalculo();
       System.out.println("---Resultado---");
       System.out.println("Aluno(a): " + aluno);
       System.out.println("Média Ponderada: " + String.format("%.2f", resultado));
   }
}
