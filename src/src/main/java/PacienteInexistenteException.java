public class PacienteInexistenteException extends Exception {

    public PacienteInexistenteException() {

        super("Paciente não encontrado.");

    }

    public PacienteInexistenteException(String mensagem) {

        super(mensagem);

    }

}