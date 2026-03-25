package com.mycompany.aula05;

public class ContaBanco {

    private Cliente cliente;
    private int numConta;
    protected String tipo;
    private float saldo;
    boolean status;

    public ContaBanco(Cliente cliente, int numConta, String tipo) {
        this.cliente = cliente;
        this.numConta = numConta;
        this.tipo = tipo;
        this.saldo = 0;
        this.status = true;

    }

    @Override
    public String toString() {
        return "\n=== INFORMACOES DA CONTA ==="
                + "\nDono da Conta: " + cliente.getNome()
                + "\nNumero da conta: " + numConta
                + "\nTipo: " + tipo
                + "\nSaldo Atual: R$ " + saldo
                + "\nStatus: " + (status ? "Ativa" : "Inativa")
                + "\n============================\n";
    }

    public void depositar(float valor) {
        if (this.isStatus()) {
            this.setSaldo(this.getSaldo() + valor);
            System.out.println("Deposito realizado com suceso na conta de " + this.getCliente().getNome());
        } else {
            System.out.println("Essa conta nao esta ativa!");
        }
    }

    public void sacar(float valor) {
        if (this.isStatus()) {
            if (this.getSaldo() >= valor) {
                this.setSaldo(this.getSaldo() - valor);
            } else {
                System.out.println("Operacao invalida, saldo insuficiente! Seu saldo atual e: " + this.getSaldo());
            }
        } else {
            System.out.println("Conta inativa");
        }
    }

    public Cliente getCliente() {
        return cliente;
    }

    public int getNumConta() {
        return numConta;
    }

    public void setNumConta(int numConta) {
        this.numConta = numConta;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

}
