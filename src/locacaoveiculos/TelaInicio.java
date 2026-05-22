package locacaoveiculos;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class TelaInicio extends JFrame {
    private JTable tabelaLocacoes;
    private DefaultTableModel modeloTabela;
    private JButton btnAdicionar;
    private JButton btnAtualizar;
    private JButton btnExcluir;

    private static final String[] COLUNAS = {
        "ID", "Tipo", "Modelo", "Cliente", "Funcionario", "Dias", "Diaria (R$)", "Orcamento (R$)"
    };

    private static final Color COR_FUNDO       = new Color(247, 247, 242);
    private static final Color COR_PAINEL      = new Color(255, 255, 252);
    private static final Color COR_BORDA       = new Color(222, 228, 226);
    private static final Color COR_PRIMARIA    = new Color(86, 164, 176);
    private static final Color COR_PRIMARIA_HOV = new Color(68, 145, 158);
    private static final Color COR_TEXTO       = new Color(38, 48, 50);
    private static final Color COR_TEXTO_SUAVE = new Color(104, 117, 120);
    private static final Color COR_LINHA_PAR   = new Color(255, 255, 252);
    private static final Color COR_LINHA_IMPAR = new Color(240, 246, 246);
    private static final Color COR_SELECAO     = new Color(207, 232, 236);

    public TelaInicio() {
        inicializarTela();
        construirInterface();
        carregarLocacoes();
        setVisible(true);
    }

    private void inicializarTela() {
        setTitle("Locadora de Veiculos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1080, 620);
        setMinimumSize(new Dimension(900, 500));
        setLocationRelativeTo(null);
        setBackground(COR_FUNDO);
        getContentPane().setBackground(COR_FUNDO);
        setLayout(new BorderLayout());
    }

    private void construirInterface() {
        add(criarPainelTopo(), BorderLayout.NORTH);
        add(criarPainelTabela(), BorderLayout.CENTER);
    }

    private JPanel criarPainelTopo() {
        JPanel painel = new JPanel(new BorderLayout(20, 12));
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(24, 28, 14, 28));

        JPanel blocoTitulo = new JPanel(new GridLayout(2, 1, 0, 4));
        blocoTitulo.setOpaque(false);

        JLabel lblTitulo = new JLabel("Locadora de Veiculos");
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        lblTitulo.setForeground(COR_TEXTO);

        JLabel lblSub = new JLabel("Cadastro e visualizacao de locacoes");
        lblSub.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblSub.setForeground(COR_TEXTO_SUAVE);

        blocoTitulo.add(lblTitulo);
        blocoTitulo.add(lblSub);

        JPanel blocoAcoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        blocoAcoes.setOpaque(false);

        btnAtualizar = criarBotaoSecundario("Atualizar");
        btnExcluir = criarBotaoSecundario("Excluir");
        btnAdicionar = criarBotao("Adicionar");

        btnAtualizar.addActionListener(e -> carregarLocacoes());
        btnExcluir.addActionListener(e -> excluirLocacao());
        btnAdicionar.addActionListener(e -> abrirCadastro());

        blocoAcoes.add(btnAtualizar);
        blocoAcoes.add(btnExcluir);
        blocoAcoes.add(btnAdicionar);

        painel.add(blocoTitulo, BorderLayout.WEST);
        painel.add(blocoAcoes, BorderLayout.EAST);
        return painel;
    }

    private JPanel criarPainelTabela() {
        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(COR_FUNDO);
        painel.setBorder(new EmptyBorder(8, 28, 28, 28));

        modeloTabela = new DefaultTableModel(COLUNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaLocacoes = new JTable(modeloTabela);
        estilizarTabela();

        JScrollPane scroll = new JScrollPane(tabelaLocacoes);
        scroll.setBackground(COR_PAINEL);
        scroll.getViewport().setBackground(COR_PAINEL);
        scroll.setBorder(BorderFactory.createLineBorder(COR_BORDA, 1, true));

        painel.add(scroll, BorderLayout.CENTER);
        return painel;
    }

    private void estilizarTabela() {
        JTableHeader header = tabelaLocacoes.getTableHeader();
        header.setBackground(COR_PRIMARIA);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(header.getWidth(), 38));
        header.setReorderingAllowed(false);

        tabelaLocacoes.setBackground(COR_PAINEL);
        tabelaLocacoes.setForeground(COR_TEXTO);
        tabelaLocacoes.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabelaLocacoes.setRowHeight(34);
        tabelaLocacoes.setSelectionBackground(COR_SELECAO);
        tabelaLocacoes.setSelectionForeground(COR_TEXTO);
        tabelaLocacoes.setGridColor(COR_BORDA);
        tabelaLocacoes.setShowHorizontalLines(true);
        tabelaLocacoes.setShowVerticalLines(false);
        tabelaLocacoes.setIntercellSpacing(new Dimension(0, 1));
        tabelaLocacoes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelaLocacoes.setFillsViewportHeight(true);

        tabelaLocacoes.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(column == 0 || column == 5 ? CENTER : LEFT);
                setBorder(new EmptyBorder(0, 10, 0, 10));

                if (isSelected) {
                    setBackground(COR_SELECAO);
                    setForeground(COR_TEXTO);
                } else {
                    setBackground(row % 2 == 0 ? COR_LINHA_PAR : COR_LINHA_IMPAR);
                    setForeground(COR_TEXTO);
                }
                return this;
            }
        });

        int[] larguras = {45, 90, 170, 170, 160, 55, 110, 130};
        for (int i = 0; i < larguras.length; i++) {
            tabelaLocacoes.getColumnModel().getColumn(i).setPreferredWidth(larguras[i]);
        }

    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isRollover() ? COR_PRIMARIA_HOV : COR_PRIMARIA);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(COR_PRIMARIA);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 38));
        return btn;
    }

    private JButton criarBotaoSecundario(String texto) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setForeground(COR_TEXTO);
        btn.setBackground(COR_PAINEL);
        btn.setBorder(BorderFactory.createLineBorder(COR_BORDA, 1, true));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 38));
        return btn;
    }

    public void carregarLocacoes() {
        modeloTabela.setRowCount(0);

        LocacaoVeiculos dao = new LocacaoVeiculos();
        ArrayList<LocacaoVeiculos> listaLocacoes = dao.readLocacoes();

        for (LocacaoVeiculos locacao : listaLocacoes) {
            Object[] linha = {
                locacao.getID(),
                locacao.getTipoVeiculo(),
                locacao.getModeloVeiculo(),
                locacao.getCliente(),
                locacao.getFuncionario(),
                locacao.getQuantidadeDias(),
                String.format(java.util.Locale.US, "%.2f", locacao.getValorDiaria()),
                String.format(java.util.Locale.US, "%.2f", locacao.getOrcamentoFinal())
            };
            modeloTabela.addRow(linha);
        }

        atualizarContador();
    }

    private void atualizarContador() {
        int total = tabelaLocacoes.getRowCount();
        setTitle("Locadora de Veiculos (" + total + " locacao" + (total != 1 ? "es" : "") + ")");
    }

    public void abrirHome() {
        setVisible(true);
    }

    private void abrirCadastro() {
        new TelaLocacao(this);
    }

    private void excluirLocacao() {
        int linhaSelecionada = tabelaLocacoes.getSelectedRow();

        if (linhaSelecionada < 0) {
            JOptionPane.showMessageDialog(this,
                "Selecione uma locacao na tabela antes de excluir.",
                "Nenhuma locacao selecionada", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int linhaModelo = tabelaLocacoes.convertRowIndexToModel(linhaSelecionada);
        int id = (int) modeloTabela.getValueAt(linhaModelo, 0);
        String cliente = String.valueOf(modeloTabela.getValueAt(linhaModelo, 3));

        int confirmacao = JOptionPane.showConfirmDialog(this,
            "Tem certeza que deseja excluir a locacao de \"" + cliente + "\"?",
            "Confirmar exclusao",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        LocacaoVeiculos locacao = new LocacaoVeiculos();
        boolean sucesso = locacao.deleteLocacao(id);

        if (sucesso) {
            JOptionPane.showMessageDialog(this,
                "Locacao excluida com sucesso.",
                "Excluida", JOptionPane.INFORMATION_MESSAGE);
            carregarLocacoes();
        } else {
            JOptionPane.showMessageDialog(this,
                "Erro ao excluir. Verifique a conexao com o banco de dados.",
                "Erro ao excluir", JOptionPane.ERROR_MESSAGE);
        }
    }
}
