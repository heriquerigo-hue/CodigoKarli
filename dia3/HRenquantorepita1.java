import java.util.Scanner;
public class HRenquantorepita1 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		float nota1 = 0, nota2, nota3, nota4, media;
		int contador = 0, quantAlunos;
		String nomeAluno, disciplina;
		System.out.println("Informe a quantidade de alunos: ");
		quantAlunos = entrada.nextInt();
		while (contador < quantAlunos) {
			System.out.println("Digite o nome do aluno: ");
			nomeAluno = entrada.nextLine();
			System.out.println("Informe uma disciplina: ");
			disciplina = entrada.nextLine();
			System.out.println("Digite as notas do aluno: ");
			nota1 = entrada.nextFloat();
			nota2 = entrada.nextFloat();
			nota3 = entrada.nextFloat();
			nota4 = entrada.nextFloat();
			media = (nota1+nota2+nota3+nota4)/4;
			System.out.println("Nome do aluno: " + nomeAluno);
			System.out.println("Disciplina: " + disciplina);
			System.out.println("Média: " + media);
			if (media >= 6) {
				System.out.println("Aluno aprovado.");
			}
			else {
				System.out.println("Aluno reprovado.");
			}
			contador +=1;
		}
	}
}