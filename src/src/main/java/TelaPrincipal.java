import javax.swing.*;
import java.io.IOException;

public class TelaPrincipal extends JFrame {

    private SistemaClinicaInterface sistema;

    public TelaPrincipal() {

        sistema = new SistemaClinicaMap();

        setTitle("Sistema Clínica");

        setSize(500,400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        criarMenu();

        setLocationRelativeTo(null);

        setVisible(true);

    }

    private void criarMenu() {

        JMenuBar barra = new JMenuBar();

        JMenu menu = new JMenu("Opções");

        JMenuItem cadastrar = new JMenuItem("Cadastrar");
        JMenuItem pesquisar = new JMenuItem("Pesquisar");
        JMenuItem apagar = new JMenuItem("Apagar");
        JMenuItem salvar = new JMenuItem("Salvar");

        menu.add(cadastrar);
        menu.add(pesquisar);
        menu.add(apagar);
        menu.add(salvar);

        barra.add(menu);

        setJMenuBar(barra);

        cadastrar.addActionListener(e -> cadastrarPaciente());
        pesquisar.addActionListener(e -> pesquisarPaciente());
        apagar.addActionListener(e -> apagarPaciente());
        salvar.addActionListener(e -> salvarDados());

    }

    private void cadastrarPaciente() {

        String nome = JOptionPane.showInputDialog("Nome:");

        int idade = Integer.parseInt(
                JOptionPane.showInputDialog("Idade:")
        );

        String cpf = JOptionPane.showInputDialog("CPF:");

        String telefone = JOptionPane.showInputDialog("Telefone:");

        Paciente p =
                new Paciente(nome, idade, cpf, telefone);

        if (sistema.cadastrarPaciente(p)) {

            JOptionPane.showMessageDialog(this,
                    "Paciente cadastrado.");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Paciente já existe.");

        }

    }

    private void pesquisarPaciente() {

        String cpf =
                JOptionPane.showInputDialog("CPF:");

        Paciente p =
                sistema.pesquisarPaciente(cpf);

        if (p == null) {

            JOptionPane.showMessageDialog(this,
                    "Paciente não encontrado.");

        } else {

            JOptionPane.showMessageDialog(this,
                    p);

        }

    }

    private void apagarPaciente() {

        String cpf =
                JOptionPane.showInputDialog("CPF:");

        try {

            sistema.removerPaciente(cpf);

            JOptionPane.showMessageDialog(this,
                    "Paciente removido.");

        }

        catch (PacienteInexistenteException e) {

            JOptionPane.showMessageDialog(this,
                    e.getMessage());

        }

    }

    private void salvarDados() {

        try {

            sistema.salvarDados();

            JOptionPane.showMessageDialog(this,
                    "Dados salvos.");

        }

        catch (IOException e) {

            JOptionPane.showMessageDialog(this,
                    "Erro ao salvar.");

        }

    }

}