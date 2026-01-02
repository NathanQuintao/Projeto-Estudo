package br.com.alura.bytebank.domain.conta;

import br.com.alura.bytebank.ConnectionFactory;
import br.com.alura.bytebank.domain.RegraDeNegocioException;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Set;

public class ContaService {

    private ConnectionFactory connection;

    public ContaService() {
        this.connection = new ConnectionFactory();
    }

    // --- AQUI ESTÁ A ALTERAÇÃO DO CURSO (USANDO O DAO) ---
    public void abrir(DadosAberturaConta dadosDaConta) {
        Connection conn = connection.recuperarConexao();
        // Chama o DAO apenas para salvar no banco
        new ContaDAO(conn).salvar(dadosDaConta);
    }

    // --- MÉTODOS ANTIGOS (Mantive eles aqui para não quebrar o código por enquanto) ---
    // Nota: Eles ainda não estão buscando do banco, pois no curso o instrutor altera isso depois.

    public Set<Conta> listarContasAbertas() {
        // Por enquanto retorna null ou vazio até você implementar o DAO.listar()
        return null;
    }

    public BigDecimal consultarSaldo(Integer numeroDaConta) {
        var conta = buscarContaPorNumero(numeroDaConta);
        return conta.getSaldo();
    }

    public void realizarSaque(Integer numeroDaConta, BigDecimal valor) {
        var conta = buscarContaPorNumero(numeroDaConta);
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraDeNegocioException("Valor do saque deve ser superior a zero!");
        }

        if (valor.compareTo(conta.getSaldo()) > 0) {
            throw new RegraDeNegocioException("Saldo insuficiente!");
        }

        conta.sacar(valor);
    }

    public void realizarDeposito(Integer numeroDaConta, BigDecimal valor) {
        var conta = buscarContaPorNumero(numeroDaConta);
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraDeNegocioException("Valor do deposito deve ser superior a zero!");
        }

        conta.depositar(valor);
    }

    public void encerrar(Integer numeroDaConta) {
        var conta = buscarContaPorNumero(numeroDaConta);
        if (conta.possuiSaldo()) {
            throw new RegraDeNegocioException("Conta não pode ser encerrada pois ainda possui saldo!");
        }
        // A lógica de remover da lista foi tirada temporariamente até implementar o delete no DAO
    }

    private Conta buscarContaPorNumero(Integer numero) {
        // Esse método vai precisar do DAO.buscarPorNumero() em breve.
        // Se você rodar 'Sacar' agora, vai dar erro porque não tem mais lista em memória.
        // O foco agora é testar apenas o 'ABRIR'.
        return null;
    }
}