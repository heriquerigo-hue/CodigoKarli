import java.util.Scanner;
public class HRenquantorepita4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		float nota1, nota2, nota3, nota4, media;
		String nomeAluno, respostaUsuario, disciplina;
		do {
			System.out.println("Informe o nome do aluno: ");
			nomeAluno = entrada.nextLine();
			System.out.println("Informe a disciplina: ");
			disciplina = entrada.nextLine();
			System.out.println("Informe as 4 notas do aluno: ");
			nota1 = entrada.nextFloat();
			nota2 = entrada.nextFloat();
			nota3 = entrada.nextFloat();
			nota4 = entrada.nextFloat();
			media = (nota1+nota2+nota3+nota4)/4;
			System.out.println("\n=========== RESUMO DAS OPERAÇÕES ============");
			System.out.println("Aluno: " + nomeAluno);
			System.out.println("Disciplina: " + disciplina);
			System.out.println("Média: " + media);
			if (media >= 6) {
				System.out.println("Aluno aprovado.");
			}
			else {
				System.out.println("Aluno reprovado.");
			}
			System.out.println("Deseja cadastrar outro aluno? (S/N)");
			respostaUsuario = entrada.nextLine();
		} while (respostaUsuario != "N");
		System.out.println("Programa encerrado com sucesso.");
	}
}