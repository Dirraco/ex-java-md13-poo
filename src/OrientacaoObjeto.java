import com.orientacaoobjeto.entity.Aluno;

import java.util.Scanner;

/**
 * Classe principal responsável por executar o fluxo do programa.
 *
 * Responsabilidades desta classe:
 * - Ler os dados do usuário (quantidade de alunos, nomes, notas).
 * - Criar objetos do tipo Aluno.
 * - Delegar ao objeto Aluno a responsabilidade de validar notas e calcular média.
 * - Exibir os resultados finais.
 *
 * Obs: Esta classe NÃO faz validações de regra de negócio.
 * Ela apenas orquestra a execução.
 */
public class OrientacaoObjeto {

    public static void main(String[] args) {

        // Scanner utilizado para entrada de dados pelo terminal
        Scanner scanner = new Scanner(System.in);

        // Solicita a quantidade de alunos que serão cadastrados
        System.out.println("quantos alunos vão existir: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consome quebra de linha

        // Vetor responsável por armazenar os objetos Aluno
        Aluno[] vetor = new Aluno[n];

        // Loop responsável pela criação de cada aluno
        for (int i = 0; i < n; i++) {

            // Leitura do nome do aluno
            System.out.println("Qual o nome do aluno: ");
            String nome = scanner.nextLine();

            // Leitura da quantidade de provas do aluno
            System.out.println("Quantas provas ele teve: ");
            int prova = scanner.nextInt();
            scanner.nextLine(); // consome quebra de linha

            // Criação do objeto Aluno utilizando construtor parametrizado
            Aluno aluno = new Aluno(nome, prova);
            vetor[i] = aluno;

            // Loop responsável por inserir as notas do aluno
            for (int p = 0; p < prova; p++) {

                System.out.println("qual a nota da prova");
                double notaProva = scanner.nextDouble();
                scanner.nextLine(); // consome quebra de linha

                /*
                 * A tentativa de adicionar a nota é delegada ao objeto Aluno.
                 * Caso a nota seja inválida, a exceção é tratada aqui.
                 */
                try {
                    aluno.adicionarNota(notaProva);
                } catch (IllegalArgumentException e) {
                    // Exibe a mensagem de erro definida na classe Aluno
                    System.out.println(e.getMessage());

                    // Decrementa o contador para forçar a repetição da mesma prova
                    p--;
                }
            }
        }

        // Loop responsável por exibir os dados finais de cada aluno
        for (int i = 0; i < vetor.length; i++) {

            System.out.println("Aluno: " + vetor[i].getNome());
            System.out.println("Média: " + vetor[i].calcularMedia());
            System.out.println("----------------");
        }

        // Encerra o scanner
        scanner.close();
    }
}
