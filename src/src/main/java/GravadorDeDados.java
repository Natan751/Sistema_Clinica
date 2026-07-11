import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class GravadorDeDados {

    public static final String ARQUIVO = "pacientes.dat";

    public void salvarPacientes(Map<String, Paciente> pacientes)
            throws IOException {

        ObjectOutputStream out =
                new ObjectOutputStream(
                        new FileOutputStream(ARQUIVO));

        out.writeObject(pacientes);

        out.close();

    }

    @SuppressWarnings("unchecked")
    public Map<String, Paciente> recuperarPacientes()
            throws IOException {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(ARQUIVO));

            Map<String, Paciente> pacientes =
                    (Map<String, Paciente>) in.readObject();

            in.close();

            return pacientes;

        } catch (FileNotFoundException e) {

            return new HashMap<>();

        } catch (ClassNotFoundException e) {

            return new HashMap<>();

        }

    }

}