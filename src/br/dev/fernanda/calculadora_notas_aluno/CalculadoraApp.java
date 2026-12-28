package br.dev.fernanda.calculadora_notas_aluno;

public class CalculadoraApp {
    public static void main(String[] args) {
        System.out.println("Iniciando o programa...");
        System.out.println("Dados do Aluno");
        CalculadoraNotasAluno calculadora = new CalculadoraNotasAluno();
        calculadora.exibirResultado();
    }
}