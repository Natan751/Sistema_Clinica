import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class SistemaClinicaMap implements SistemaClinicaInterface {

    private Map<String, Paciente> pacientes;
    private GravadorDeDados gravador;

    public SistemaClinicaMap() {

        pacientes = new HashMap<>();
        gravador = new GravadorDeDados();

    }

    @Override
    public boolean cadastrarPaciente(Paciente paciente) {

        if (pacientes.containsKey(paciente.getCpf())) {
            return false;
        }

        pacientes.put(paciente.getCpf(), paciente);

        return true;
    }

    @Override
    public Paciente pesquisarPaciente(String cpf) {

        return pacientes.get(cpf);

    }

    @Override
    public boolean removerPaciente(String cpf)
            throws PacienteInexistenteException {

        if (!pacientes.containsKey(cpf)) {

            throw new PacienteInexistenteException();

        }

        pacientes.remove(cpf);

        return true;

    }

    @Override
    public Collection<Paciente> listarPacientes() {

        return pacientes.values();

    }

    @Override
    public void salvarDados() throws IOException {

        gravador.salvarPacientes(pacientes);

    }

    @Override
    public void recuperarDados() throws IOException {

        pacientes = gravador.recuperarPacientes();

    }

}