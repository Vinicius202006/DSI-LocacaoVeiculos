package locacaoveiculos;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TelaLocacao extends JDialog {
    private JComboBox<String> campoTipoVeiculo;
    private JTextField campoModeloVeiculo;
    private JTextField campoCliente;
    private JTextField campoFuncionario;
    private JTextField campoQuantidadeDias;
    private JTextField campoValorDiaria;
    private JTextField campoOrcamentoFinal;
    private JButton btnSalvar;
    private JButton btnCancelar;

    private final TelaInicio screenHome;

    private static final Color COR_FUNDO        = new Color(247, 247, 242);
    private static final Color COR_PAINEL       = new Color(255, 255, 252);
    private static final Color COR_HEADER       = new Color(247, 247, 242);
    private static final Color COR_PRIMARIA     = new Color(86, 164, 176);
    private static final Color COR_PRIMARIA_HOV = new Color(68, 145, 158);
    private static final Color COR_CINZA        = new Color(222, 228, 226);
    private static final Color COR_CINZA_HOV    = new Color(207, 216, 214);
    private static final Color COR_TEXTO        = new Color(38, 48, 50);
    private static final Color COR_TEXTO_SUAVE  = new Color(104, 117, 120);
    private static final Color COR_ERRO         = new Color(255, 80, 80);

    public TelaLocacao(TelaInicio parent) {
        super(parent, "Locadora - Nova Locacao", true);
        this.screenHome = parent;
        inicializarTela();
        construirInterface();
        setVisible(true);
    }

    private void inicializarTela() {
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setSize(500, 680);
        setResizable(false);
        setLocationRelativeTo(screenHome);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout());
    }

    private void construirInterface() {
        add(criarPainelTopo(), BorderLayout.NORTH);
        add(criarPainelFormulario(), BorderLayout.CENTER);
        add(criarPainelBotoes(), BorderLayout.SOUTH);
    }

    private JPanel criarPainelTopo() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_HEADER);
        painel.setBorder(new EmptyBorder(18, 24, 18, 24));

        JLabel lblTitulo = new JLabel("Nova Locacao");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblSub = new JLabel("Cadastre o veiculo, cliente, funcionario e periodo");
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblSub.setForeground(COR_TEXTO_SUAVE);

        JPanel blocoTexto = new JPanel(new GridLayout(2, 1, 0, 4));
        blocoTexto.setOpaque(false);
        blocoTexto.add(lblTitulo);
        blocoTexto.add(lblSub);

        painel.add(blocoTexto, BorderLayout.CENTER);

        JSeparator sep = new JSeparator();
        sep.setForeground(COR_CINZA);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(COR_HEADER);
        wrapper.add(painel, BorderLayout.CENTER);
        wrapper.add(sep, BorderLayout.SOUTH);
        return wrapper;
    }

    private JPanel criarPainelFormulario() {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(COR_PAINEL);
        painel.setBorder(new EmptyBorder(24, 32, 16, 32));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridwidth = GridBagConstraints.REMAINDER;

        painel.add(criarLabel("Tipo do veiculo"), gbc);
        campoTipoVeiculo = criarComboTipo();
        painel.add(campoTipoVeiculo, gbc);

        painel.add(criarLabel("Modelo do veiculo"), gbc);
        campoModeloVeiculo = criarCampo("Ex: Fiat Argo, Sprinter, Onibus Marcopolo");
        painel.add(campoModeloVeiculo, gbc);

        painel.add(criarLabel("Cliente"), gbc);
        campoCliente = criarCampo("Nome do cliente");
        painel.add(campoCliente, gbc);

        painel.add(criarLabel("Funcionario"), gbc);
        campoFuncionario = criarCampo("Nome do funcionario responsavel");
        painel.add(campoFuncionario, gbc);

        painel.add(criarLabel("Quantidade de dias"), gbc);
        campoQuantidadeDias = criarCampo("Ex: 5");
        campoQuantidadeDias.addKeyListener(apenasNumeros());
        painel.add(campoQuantidadeDias, gbc);

        painel.add(criarLabel("Valor da diaria (R$)"), gbc);
        campoValorDiaria = criarCampo("Ex: 180.00");
        campoValorDiaria.addKeyListener(apenasDecimal());
        painel.add(campoValorDiaria, gbc);

        painel.add(criarLabel("Orcamento final (R$)"), gbc);
        campoOrcamentoFinal = criarCampo("");
        campoOrcamentoFinal.setEditable(false);
        campoOrcamentoFinal.setText("0.00");
        painel.add(campoOrcamentoFinal, gbc);

        adicionarCalculoAutomatico();

        gbc.weighty = 1.0;
        painel.add(Box.createVerticalGlue(), gbc);

        return painel;
    }

    private JPanel criarPainelBotoes() {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        painel.setBackground(COR_HEADER);
        painel.setBorder(new EmptyBorder(14, 24, 14, 24));

        btnCancelar = criarBotao("Cancelar", COR_CINZA, COR_CINZA_HOV, COR_TEXTO);
        btnSalvar   = criarBotao("Adicionar", COR_PRIMARIA, COR_PRIMARIA_HOV, Color.WHITE);

        btnCancelar.addActionListener(e -> dispose());
        btnSalvar.addActionListener(e -> salvar());

        getRootPane().setDefaultButton(btnSalvar);

        painel.add(btnCancelar);
        painel.add(btnSalvar);

        JSeparator sep = new JSeparator();
        sep.setForeground(COR_CINZA);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(COR_HEADER);
        wrapper.add(sep, BorderLayout.NORTH);
        wrapper.add(painel, BorderLayout.CENTER);
        return wrapper;
    }

    private void salvar() {
        resetarBordas();

        String tipoVeiculo = (String) campoTipoVeiculo.getSelectedItem();
        String modeloVeiculo = campoModeloVeiculo.getText().trim();
        String cliente = campoCliente.getText().trim();
        String funcionario = campoFuncionario.getText().trim();
        String diasTxt = campoQuantidadeDias.getText().trim();
        String diariaTxt = campoValorDiaria.getText().trim();

        boolean valido = true;
        if (modeloVeiculo.isEmpty()) { marcarErro(campoModeloVeiculo); valido = false; }
        if (cliente.isEmpty())       { marcarErro(campoCliente);       valido = false; }
        if (funcionario.isEmpty())   { marcarErro(campoFuncionario);   valido = false; }
        if (diasTxt.isEmpty())       { marcarErro(campoQuantidadeDias); valido = false; }
        if (diariaTxt.isEmpty())     { marcarErro(campoValorDiaria);   valido = false; }

        if (!valido) {
            JOptionPane.showMessageDialog(this,
                "Preencha todos os campos destacados em vermelho.",
                "Campos obrigatorios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int quantidadeDias;
        double valorDiaria;

        try {
            quantidadeDias = Integer.parseInt(diasTxt);
            if (quantidadeDias <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            marcarErro(campoQuantidadeDias);
            JOptionPane.showMessageDialog(this, "Quantidade de dias invalida.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            valorDiaria = Double.parseDouble(diariaTxt.replace(",", "."));
            if (valorDiaria <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            marcarErro(campoValorDiaria);
            JOptionPane.showMessageDialog(this, "Valor da diaria invalido. Use ponto como separador decimal.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocacaoVeiculos locacao = new LocacaoVeiculos();
        boolean sucesso = locacao.createLocacao(tipoVeiculo, modeloVeiculo, cliente, funcionario, quantidadeDias, valorDiaria);

        if (sucesso) {
            JOptionPane.showMessageDialog(this,
                "Locacao cadastrada com sucesso! Orcamento: R$ " + calcularOrcamentoFormatado(),
                "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            if (screenHome != null) {
                screenHome.carregarLocacoes();
            }
            dispose();
        } else {
            JOptionPane.showMessageDialog(this,
                "Erro ao cadastrar a locacao. Verifique a conexao com o banco de dados.",
                "Erro ao salvar", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JComboBox<String> criarComboTipo() {
        JComboBox<String> combo = new JComboBox<>(new String[]{"Carro", "Van", "Onibus", "Caminhao"});
        combo.setBackground(COR_PAINEL);
        combo.setForeground(COR_TEXTO);
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        combo.setPreferredSize(new Dimension(0, 36));
        return combo;
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(COR_TEXTO_SUAVE);
        return label;
    }

    private JTextField criarCampo(String placeholder) {
        JTextField campo = new JTextField();
        campo.setBackground(COR_PAINEL);
        campo.setForeground(COR_TEXTO);
        campo.setCaretColor(COR_TEXTO);
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(0, 36));
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_CINZA, 1, true),
            new EmptyBorder(4, 10, 4, 10)
        ));
        campo.putClientProperty("JTextField.placeholderText", placeholder);
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COR_PRIMARIA, 1, true),
                    new EmptyBorder(4, 10, 4, 10)
                ));
            }

            @Override
            public void focusLost(FocusEvent e) {
                campo.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(COR_CINZA, 1, true),
                    new EmptyBorder(4, 10, 4, 10)
                ));
            }
        });
        return campo;
    }

    private JButton criarBotao(String texto, Color corFundo, Color corHover, Color corTexto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? corHover : corFundo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setForeground(corTexto);
        btn.setBackground(corFundo);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130, 38));
        return btn;
    }

    private void marcarErro(JTextField campo) {
        campo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_ERRO, 2, true),
            new EmptyBorder(4, 10, 4, 10)
        ));
    }

    private void resetarBordas() {
        for (JTextField campo : new JTextField[]{
            campoModeloVeiculo, campoCliente, campoFuncionario, campoQuantidadeDias, campoValorDiaria
        }) {
            campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COR_CINZA, 1, true),
                new EmptyBorder(4, 10, 4, 10)
            ));
        }
    }

    private void adicionarCalculoAutomatico() {
        DocumentListener listener = new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { atualizarOrcamento(); }
            @Override public void removeUpdate(DocumentEvent e) { atualizarOrcamento(); }
            @Override public void changedUpdate(DocumentEvent e) { atualizarOrcamento(); }
        };
        campoQuantidadeDias.getDocument().addDocumentListener(listener);
        campoValorDiaria.getDocument().addDocumentListener(listener);
    }

    private void atualizarOrcamento() {
        campoOrcamentoFinal.setText(calcularOrcamentoFormatado());
    }

    private String calcularOrcamentoFormatado() {
        try {
            int dias = Integer.parseInt(campoQuantidadeDias.getText().trim());
            double diaria = Double.parseDouble(campoValorDiaria.getText().trim().replace(",", "."));
            return String.format(java.util.Locale.US, "%.2f", dias * diaria);
        } catch (NumberFormatException ex) {
            return "0.00";
        }
    }

    private KeyAdapter apenasNumeros() {
        return new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar()) && e.getKeyChar() != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
            }
        };
    }

    private KeyAdapter apenasDecimal() {
        return new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                JTextField src = (JTextField) e.getSource();
                if (!Character.isDigit(c) && c != '.' && c != ',' && c != KeyEvent.VK_BACK_SPACE) {
                    e.consume();
                }
                if ((c == '.' || c == ',') && (src.getText().contains(".") || src.getText().contains(","))) {
                    e.consume();
                }
            }
        };
    }
}
