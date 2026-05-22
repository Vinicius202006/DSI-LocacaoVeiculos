package locacaoveiculos;

import java.sql.PreparedStatement;
import java.util.ArrayList;

public class LocacaoVeiculos {
    private int ID;
    private String TipoVeiculo;
    private String ModeloVeiculo;
    private String Cliente;
    private String Funcionario;
    private int QuantidadeDias;
    private double ValorDiaria;
    private double OrcamentoFinal;

    public static void main(String[] args) {
        new TelaInicio();
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getTipoVeiculo() {
        return TipoVeiculo;
    }

    public void setTipoVeiculo(String TipoVeiculo) {
        this.TipoVeiculo = TipoVeiculo;
    }

    public String getModeloVeiculo() {
        return ModeloVeiculo;
    }

    public void setModeloVeiculo(String ModeloVeiculo) {
        this.ModeloVeiculo = ModeloVeiculo;
    }

    public String getCliente() {
        return Cliente;
    }

    public void setCliente(String Cliente) {
        this.Cliente = Cliente;
    }

    public String getFuncionario() {
        return Funcionario;
    }

    public void setFuncionario(String Funcionario) {
        this.Funcionario = Funcionario;
    }

    public int getQuantidadeDias() {
        return QuantidadeDias;
    }

    public void setQuantidadeDias(int QuantidadeDias) {
        this.QuantidadeDias = QuantidadeDias;
    }

    public double getValorDiaria() {
        return ValorDiaria;
    }

    public void setValorDiaria(double ValorDiaria) {
        this.ValorDiaria = ValorDiaria;
    }

    public double getOrcamentoFinal() {
        return OrcamentoFinal;
    }

    public void setOrcamentoFinal(double OrcamentoFinal) {
        this.OrcamentoFinal = OrcamentoFinal;
    }

    public ArrayList<LocacaoVeiculos> readLocacoes() {
        Conexao db = new Conexao();
        ArrayList<LocacaoVeiculos> listaLocacoes = new ArrayList<>();

        try {
            if (db.openConnection() == null) {
                return listaLocacoes;
            }

            String query = "SELECT * FROM Locacoes ORDER BY ID DESC";
            db.resultSet = db.stmt.executeQuery(query);

            while (db.resultSet.next()) {
                LocacaoVeiculos locacao = new LocacaoVeiculos();
                locacao.setID(db.resultSet.getInt("ID"));
                locacao.setTipoVeiculo(db.resultSet.getString("TipoVeiculo"));
                locacao.setModeloVeiculo(db.resultSet.getString("ModeloVeiculo"));
                locacao.setCliente(db.resultSet.getString("Cliente"));
                locacao.setFuncionario(db.resultSet.getString("Funcionario"));
                locacao.setQuantidadeDias(db.resultSet.getInt("QuantidadeDias"));
                locacao.setValorDiaria(db.resultSet.getDouble("ValorDiaria"));
                locacao.setOrcamentoFinal(db.resultSet.getDouble("OrcamentoFinal"));
                listaLocacoes.add(locacao);
            }

            db.closeConnection();
        } catch (Exception e) {
            System.out.println("Erro ao listar locacoes: " + e.getMessage());
        }

        return listaLocacoes;
    }

    public boolean createLocacao(String TipoVeiculo, String ModeloVeiculo, String Cliente,
            String Funcionario, int QuantidadeDias, double ValorDiaria) {
        Conexao db = new Conexao();

        try {
            if (db.openConnection() == null) {
                return false;
            }

            double OrcamentoFinal = QuantidadeDias * ValorDiaria;
            String query = "INSERT INTO Locacoes "
                    + "(TipoVeiculo, ModeloVeiculo, Cliente, Funcionario, QuantidadeDias, ValorDiaria, OrcamentoFinal) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = db.con.prepareStatement(query);
            ps.setString(1, TipoVeiculo);
            ps.setString(2, ModeloVeiculo);
            ps.setString(3, Cliente);
            ps.setString(4, Funcionario);
            ps.setInt(5, QuantidadeDias);
            ps.setDouble(6, ValorDiaria);
            ps.setDouble(7, OrcamentoFinal);
            ps.executeUpdate();

            db.closeConnection();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao inserir locacao: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteLocacao(int ID) {
        Conexao db = new Conexao();

        try {
            if (db.openConnection() == null) {
                return false;
            }

            String query = "DELETE FROM Locacoes WHERE ID = ?";
            PreparedStatement ps = db.con.prepareStatement(query);
            ps.setInt(1, ID);
            ps.executeUpdate();

            db.closeConnection();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao deletar locacao: " + e.getMessage());
            return false;
        }
    }
}
