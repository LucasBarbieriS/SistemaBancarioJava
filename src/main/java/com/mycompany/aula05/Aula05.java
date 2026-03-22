package com.mycompany.aula05;

import java.util.ArrayList;
import java.util.Scanner;

public class Aula05 {

    static int proximoNumeroConta = 1000;

    public static int gerarNumeroConta() {
        return proximoNumeroConta++;
    }

    public static ContaBanco buscarConta(ArrayList<ContaBanco> contas, int numeroConta) {
        for (ContaBanco c : contas) {
            if (c.getNumConta() == numeroConta) {
                return c;
            }
        }
        return null;
    }

    public static boolean senhaCorreta(Scanner sc, ContaBanco conta) {
        int tentativas = 3;
        while (tentativas > 0) {
            System.out.println("Digite a senha da conta " + conta.getNumConta() + " :");
            String senha = sc.nextLine();
            if (conta.getCliente().validarSenha(senha)) {
                return true;
            }
            tentativas--;
            System.out.println("Senha incorreta, restam mais " + tentativas + " tentativa");
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op = 0;

        ArrayList<ContaBanco> contas = new ArrayList<>();

        do {
            System.out.println("-------------------------------------");
            System.out.println("Digite a opcao que deseja: ");
            System.out.println("1 - Criar nova conta");
            System.out.println("2 - Informacoes da conta");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Sair");
            System.out.println("-------------------------------------");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1: {
                    System.out.println("Digite o seu nome: ");
                    String nome = sc.nextLine();

                    System.out.println("Crie sua senha: ");
                    String senha = sc.nextLine();

                    int numeroConta = gerarNumeroConta();

                    Cliente cliente = new Cliente(nome, senha);

                    System.out.println("Digite o tipo de conta (cc para conta corrente ou cp para conta poupanca): ");
                    String tipo = sc.nextLine();

                    ContaBanco conta = new ContaBanco(cliente, numeroConta, tipo);
                    contas.add(conta);

                    System.out.println("O numero da sua conta e: " + numeroConta);
                    System.out.println("Conta criada com sucesso!");
                    break;
                }
                case 2: {
                    System.out.println("Digite o numero da sua conta para ver informacoes dela: ");
                    int contaDigitada = sc.nextInt();
                    sc.nextLine();

                    ContaBanco contaEncontrada = buscarConta(contas, contaDigitada);

                    if (contaEncontrada != null) {
                        System.out.println("Conta encontrada!");
                        if (senhaCorreta(sc, contaEncontrada)) {
                            System.out.println("\n=== INFORMACOES DA CONTA ===");
                            System.out.println("Dono da Conta: " + contaEncontrada.getCliente().getNome());
                            System.out.println("Numero da conta: " + contaEncontrada.getNumConta());
                            System.out.println("Tipo: " + contaEncontrada.getTipo());
                            System.out.println("Saldo Atual: R$ " + contaEncontrada.getSaldo());
                            System.out.println("Status: " + (contaEncontrada.isStatus() ? "Ativa" : "Inativa"));
                            System.out.println("============================\n");
                        } else {
                            System.out.println("Acesso bloqueado por segurança.");
                        }
                    } else {
                        System.out.println("Erro: Conta não encontrada!");
                    }
                    break;
                }
                case 3: {
                    System.out.println("Digite o numero da conta em que deseja realizar um deposito: ");
                    int contaDigitada = sc.nextInt();
                    sc.nextLine();

                    ContaBanco contaEncontrada = buscarConta(contas, contaDigitada);

                    if (contaEncontrada != null) {
                        System.out.println("Conta encontrada!");
                        System.out.println("Digite o valor que deseja depositar na conta " + contaEncontrada.getNumConta());
                        float deposito = sc.nextFloat();
                        sc.nextLine();
                        contaEncontrada.depositar(deposito);
                        System.out.println("Novo saldo da conta " + contaEncontrada.getSaldo());
                    } else {
                        System.out.println("Conta nao encontrada");
                    }
                    break;
                }
                case 4: {
                    System.out.println("Digite o numero da conta em que deseja realizar um saque: ");
                    int contaDigitada = sc.nextInt();
                    sc.nextLine();

                    ContaBanco contaEncontrada = buscarConta(contas, contaDigitada);

                    if (contaEncontrada != null) {
                        System.out.println("Conta encontrada!");
                        if (senhaCorreta(sc, contaEncontrada)) {
                            System.out.println("Digite o valor que deseja sacar da conta " + contaEncontrada.getNumConta());
                            float saque = sc.nextFloat();
                            sc.nextLine();
                            contaEncontrada.sacar(saque);
                            System.out.println("Saldo atualizado da conta " + contaEncontrada.getSaldo());
                        } else {
                            System.out.println("Acesso negado.");
                        }
                    } else {
                        System.out.println("Conta nao encontrada");
                    }
                    break;
                }
                case 5: {
                    System.out.println("Finalizando o sistema... Até logo!");
                    break;
                }
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (op != 5);

        sc.close();
    }
}