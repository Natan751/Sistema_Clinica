import java.util.ArrayList;
import java.util.List;

public class SistemaClinica {

    private List<Paciente> pacientes;

    public SistemaClinica() {
        pacientes = new ArrayList<>();
    }

    public void adicionarPaciente(Paciente paciente) {

        if (pacientes.contains(paciente)) {
            throw new IllegalArgumentException("Paciente já cadastrado.");
        }

        pacientes.add(paciente);
    }

    public Paciente buscarPaciente(String cpf) {

        for (Paciente p : pacientes) {

            if (p.getCpf().equals(cpf)) {
                return p;
            }

        }

        throw new IllegalArgumentException("Paciente não encontrado.");
    }

    public void listarPacientes() {

        for (Paciente p : pacientes) {
            System.out.println(p);
        }

    }

}