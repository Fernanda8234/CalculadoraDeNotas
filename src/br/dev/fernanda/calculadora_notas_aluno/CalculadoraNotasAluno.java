package br.dev.fernanda.calculadora_notas_aluno;

import java.util.Scanner;

public class CalculadoraNotasAluno {

    String aluno;
    double[] notas = new double[3];
    double[] pesos = new double[3];
    double resultado;

    public String validacaoNome(String mensagem) {

        Scanner scanner = new Scanner(System.in);

        System.out.print(mensagem);
        String nome = scanner.nextLine();

        while (!nome.matches("[a-zA-ZÀ-ÿ ]+")) {
            System.out.println("Entrada inválida! Digite apenas letras.");
            System.out.print(mensagem);
            nome = scanner.nextLine();
        }

        return nome;
    }

    public double validacaoNumero(String mensagem) {

        Scanner scanner = new Scanner(System.in);

        System.out.print(mensagem);

        while (!scanner.hasNextDouble()) {
            System.out.println("Entrada inválida! Digite apenas números.");
            scanner.next();

            System.out.print(mensagem);
        }

        return scanner.nextDouble();
    }

    public void obterDadosAlunos() {

        aluno = validacaoNome("Nome do(a) Aluno(a): ");

    }

    public void solicitarNotas() {

       obterDadosAlunos();

       notas[0] = validacaoNumero("Nota 1: ");
       notas[1] = validacaoNumero("Nota 2: ");
       notas[2] = validacaoNumero("Nota 3: ");

   }

    public void solicitarPesos() {

       solicitarNotas();

       pesos[0] = validacaoNumero("Peso 1: ");
       pesos[1] = validacaoNumero("Peso 2: ");
       pesos[2] = validacaoNumero("Peso 3: ");

   }

    public void efetuarCalculo() {

       solicitarPesos();
       double somaNotasPesos = (notas[0] * pesos[0]) + (notas[1] * pesos[1]) + (notas[2] * pesos[2]);
       double somaPesos = pesos[0] + pesos[1] + pesos[2];
       resultado = somaNotasPesos / somaPesos;

   }

    public void exibirResultado() {

       efetuarCalculo();
       System.out.println("---Resultado---");
       System.out.println("Aluno(a): " + aluno);
       System.out.println("Média Ponderada: " + String.format("%.2f", resultado));

   }

}