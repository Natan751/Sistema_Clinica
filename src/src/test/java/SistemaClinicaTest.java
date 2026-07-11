public class SistemaClinicaTest {

    public static void main(String[] args) {

        SistemaClinica sistema = new SistemaClinica();

        Paciente p1 =
                new Paciente("João",25,"111","99999-1111");

        Paciente p2 =
                new Paciente("Maria",30,"222","99999-2222");

        sistema.cadastrarPaciente(p1);
        sistema.cadastrarPaciente(p2);

        System.out.println("Pesquisa:");

        System.out.println(
                sistema.pesquisarPaciente("111"));

        try {

            sistema.removerPaciente("111");

            System.out.println("Paciente removido.");

        } catch (PacienteInexistenteException e) {

            System.out.println(e.getMessage());

        }

        System.out.println("Pacientes restantes:");

        for (Paciente p : sistema.listarPacientes()) {
            System.out.println(p);
        }

    }

}