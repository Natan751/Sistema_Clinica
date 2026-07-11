public class SistemaClinicaTest {

    public static void main(String[] args) {

        testarCadastroPesquisa();

        testarRemocao();

    }

    public static void testarCadastroPesquisa() {

        SistemaClinica sistema =
                new SistemaClinicaMap();

        Paciente p =
                new Paciente(
                        "João",
                        20,
                        "111",
                        "9999");

        sistema.cadastrarPaciente(p);

        System.out.println(
                sistema.pesquisarPaciente("111"));

    }

    public static void testarRemocao() {

        SistemaClinica sistema =
                new SistemaClinicaMap();

        Paciente p =
                new Paciente(
                        "Maria",
                        30,
                        "222",
                        "8888");

        sistema.cadastrarPaciente(p);

        try {

            sistema.removerPaciente("222");

            System.out.println("Paciente removido.");

        }

        catch (PacienteInexistenteException e) {

            System.out.println(e.getMessage());

        }

    }

}