import java.util.Scanner;

public class ProgramaPrincipal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SistemaClinica sistema = new SistemaClinica();

        try {

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Idade: ");
            int idade = Integer.parseInt(sc.nextLine());

            System.out.print("CPF: ");
            String cpf = sc.nextLine();

            System.out.print("Telefone: ");
            String telefone = sc.nextLine();

            Paciente paciente = new Paciente(nome, idade, cpf, telefone);

            sistema.adicionarPaciente(paciente);

            System.out.println("\nPaciente cadastrado!\n");

            sistema.listarPacientes();

        } catch (NumberFormatException e) {

            System.out.println("Idade inválida.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        }

        sc.close();

    }

}