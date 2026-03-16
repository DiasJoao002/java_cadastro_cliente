package gui;

import dao.ClienteDAO;
import modelo.Cliente;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClienteGUI extends JFrame {

    private JTextField txtNome;
    private JButton btnCadastrar;
    private JButton btnLimpar;
    private JButton btnSair;

    public ClienteGUI() {
        // 1. Configurações da Janela Principal (JFrame)
        setTitle("Cadastro de Cliente");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Equivale ao "Generate Center" do NetBeans
        setLayout(null); // Usando layout nulo para posicionar os itens via coordenadas

        // 2. Título superior
        JLabel lblTitulo = new JLabel("Cadastro de Cliente");
        lblTitulo.setBounds(130, 10, 150, 20);
        add(lblTitulo);

        // 3. Painel central com borda (Equivale à página 57 do PDF)
        JPanel painel = new JPanel();
        painel.setBorder(BorderFactory.createTitledBorder("Cadastrar novo Cliente"));
        painel.setBounds(20, 40, 340, 180);
        painel.setLayout(null);
        add(painel);

        // 4. Adicionando os componentes dentro do Painel
        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(20, 40, 50, 20);
        painel.add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(70, 40, 240, 25);
        painel.add(txtNome);

        btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBounds(20, 130, 100, 25);
        painel.add(btnCadastrar);

        btnLimpar = new JButton("Limpar");
        btnLimpar.setBounds(130, 130, 80, 25);
        painel.add(btnLimpar);

        btnSair = new JButton("Sair");
        btnSair.setBounds(220, 130, 80, 25);
        painel.add(btnSair);

        // --- 5. EVENTOS DOS BOTÕES ---

        // Evento do botão Sair (Equivale à página 64)
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Evento do botão Limpar (Equivale à página 69)
        btnLimpar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNome.setText("");
            }
        });

        // Evento do botão Cadastrar (Equivale à página 71)
        btnCadastrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Validação para não inserir vazio
                if (txtNome.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "O campo não pode retornar vazio");
                } else {
                    // Instancia o modelo e o DAO para salvar no banco
                    Cliente cliente = new Cliente();
                    cliente.setNome(txtNome.getText());

                    ClienteDAO dao = new ClienteDAO();
                    dao.adiciona(cliente);

                    JOptionPane.showMessageDialog(null, "Cliente " + txtNome.getText() + " inserido com sucesso!");
                    txtNome.setText(""); // Limpa o campo após salvar
                }
            }
        });
    }
}