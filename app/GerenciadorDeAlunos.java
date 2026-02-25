package app;

import java.util.ArrayList;
import java.util.Scanner;
import model.Aluno;

public class GerenciadorDeAlunos {

    private Scanner sc = new Scanner(System.in);

    // Isso aqui é o in memory cadastrando aluno
    private ArrayList<Aluno> listaAlunos = new ArrayList<>();

    public void iniciar() {

        int opcao;
// scaneando o sistema
        while (true) {

            System.out.println("\n1- Cadastrar");
            System.out.println("2- Listar");
            System.out.println("3- Atualizar peso");
            System.out.println("4- Calcular IMC");
            System.out.println("5- Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    cadastrar();
                    break;

                case 2:
                    listar();
                    break;

                case 3:
                    atualizarPeso();
                    break;

                case 4:
                    calcularImc();
                    break;
                case 5:
                    System.out.print("Digite o nome do aluno para remover: ");
                    String nomeRemover = sc.nextLine();

                    boolean removido = listaAlunos.removeIf(a -> 
                        a.getNome().equalsIgnoreCase(nomeRemover));

                    if(removido) {
                        System.out.println("Aluno removido com sucesso!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 6:
                    System.out.println("Saindo...");
                    return;
            }
        }
    }

    private void cadastrar() {

        System.out.print("Matricula: ");
        String matricula = sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Peso: ");
        double peso = sc.nextDouble();

        System.out.print("Altura: ");
        double altura = sc.nextDouble();
        sc.nextLine();

        System.out.print("Objetivo: ");
        String objetivo = sc.nextLine();

        System.out.print("Sexo: ");
        char sexo = sc.next().charAt(0);
        sc.nextLine();

        Aluno aluno = new Aluno(matricula, nome, idade, peso, altura, objetivo, sexo);

        listaAlunos.add(aluno);

        System.out.println("Aluno cadastrado!");
    }

    private void listar() {
        for (Aluno a : listaAlunos) {
            System.out.println(a);
        }
    }

    private void atualizarPeso() {

        System.out.print("Nome do aluno: ");
        String nome = sc.nextLine();

        for (Aluno a : listaAlunos) {
            if (a.getNome().equalsIgnoreCase(nome)) {

                System.out.print("Novo peso: ");
                double novoPeso = sc.nextDouble();
                sc.nextLine();

                a.setPeso(novoPeso);

                System.out.println("Peso atualizado!");
                return;
            }
        }

        System.out.println("Aluno não encontrado.");
    }

    private void calcularImc() {

        for (Aluno a : listaAlunos) {
            System.out.println(a.getNome() +
                    " IMC: " + a.calcularImc() +
                    " Classificação: " + a.classificarImcPorSexo());
        }
    }
}