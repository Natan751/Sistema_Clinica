import java.io.IOException;
import java.util.Collection;

public interface SistemaClinicaInterface {

    boolean cadastrarPaciente(Paciente paciente);

    Paciente pesquisarPaciente(String cpf);

    boolean removerPaciente(String cpf)
            throws PacienteInexistenteException;

    Collection<Paciente> listarPacientes();

    void salvarDados() throws IOException;

    void recuperarDados() throws IOException;
}