import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList();
        Scanner sc = new Scanner(System.in);

        String input;
        do {
            System.out.println("\n=============== MENU ===============");
            System.out.println("1 - Cadastrar novo aluno");
            System.out.println("2 - Listar nomes cadastrados");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Remover aluno");
            System.out.println("5 - Sair");
            System.out.println("===================================");
            System.out.print("Escolha a opção desejada: ");
            input = sc.nextLine();
            if ("1".equals(input)) {
                System.out.print("Digite o nome que quer adicionar: ");
                String nome = sc.nextLine();
                lista.add(nome);
                System.out.println("Aluno cadastrado!");
            } else if ("2".equals(input)) {
                if (lista.isEmpty()) {
                    System.out.println("Nenhum aluno cadastrado.");
                } else {
                    System.out.println("-------- ALUNOS CADASTRADOS --------");

                    for(String nomeLista : lista) {
                        System.out.println(nomeLista);
                    }

                    System.out.println("-----------------------------------");
                }
            } else if ("3".equals(input)) {
                if (lista.isEmpty()) {
                    System.out.println("Não há alunos para atualizar.");
                } else {
                    System.out.println("-------- ALUNOS CADASTRADOS --------");

                    for(String nomeLista : lista) {
                        System.out.println(nomeLista);
                    }

                    System.out.println("-----------------------------------");
                    System.out.print("Digite o nome do aluno que deseja atualizar: ");
                    String atualizarAluno = sc.nextLine();
                    if (lista.contains(atualizarAluno)) {
                        int indice = lista.indexOf(atualizarAluno);
                        System.out.print("Digite o novo nome: ");
                        String novoNome = sc.nextLine();
                        lista.set(indice, novoNome);
                        System.out.println("Aluno atualizado com sucesso!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                }
            } else if ("4".equals(input)) {
                if (lista.isEmpty()) {
                    System.out.println("Não há alunos para remover.");
                } else {
                    System.out.println("-------- ALUNOS CADASTRADOS --------");

                    for(String nomeLista : lista) {
                        System.out.println(nomeLista);
                    }

                    System.out.println("-----------------------------------");
                    System.out.print("Digite o nome do aluno que deseja remover: ");
                    String removerAluno = sc.nextLine();
                    if (lista.remove(removerAluno)) {
                        System.out.println("Aluno removido!");
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                }
            }
        } while(!"5".equals(input));

        sc.close();
    }
}