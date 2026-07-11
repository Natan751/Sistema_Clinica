import java.io.IOException;
import java.util.Scanner;

public class ProgramaPrincipal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SistemaClinica sistema = new SistemaClinica();

        try {

            sistema.recuperarDados();

        } catch (IOException e) {

            System.out.println("Nenhum arquivo encontrado.");

        }

        try {

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Idade: ");
            int idade = Integer.parseInt(sc.nextLine());

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Telefone: ");
            String telefone = sc.nextLine();

            Paciente paciente =
                    new Paciente(nome, idade, cpf, telefone);

            if (sistema.cadastrarPaciente(paciente)) {

                sistema.salvarDados();

                System.out.println("Paciente cadastrado!");

            } else {

                System.out.println("Paciente já existe.");

            }

        } catch (NumberFormatException e) {

            System.out.println("Idade inválida.");

        } catch (IOException e) {

            System.out.println("Erro ao salvar arquivo.");

        }

        sc.close();

    }

}