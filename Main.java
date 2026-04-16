import java.util.ArrayList;                                                                                                                                                                             //NEGO ESTEVE AQUI
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        double saldo = 1000.0;

        ArrayList<Double> despesas = new ArrayList<>();
        while (opcao != 5) {
            System.out.println("1 - Mostrar saldo\uD83D\uDCB2");
            System.out.println("2 - Mostrar despesas\uD83D\uDE14");
            System.out.println("3 - Pagar despesa");
            System.out.println("4 - Adicionar despesa");
            System.out.println("5 - Sair");

            opcao = sc.nextInt();
            switch (opcao) {
                case 1:
                    System.out.println("saldo atual: R$" + saldo);
                    break;
                case 2:
                    if (despesas.isEmpty()) {
                        System.out.println("Nenhuma despesa cadastrada\uD83E\uDD731.");
                    } else {
                        for (int i = 0; i < despesas.size(); i++) {
                            System.out.println(i + " - R$ " + despesas.get(i));
                        }
                    }
                    break;
                default:
                System.out.println("Digite o índice da despesa:");
                int indice = sc.nextInt();
                    if (indice >= 0 && indice < despesas.size()) {
            }
                    double valor = despesas.get(indice);

                    if (saldo >= valor) {
                        saldo -= valor;
                        despesas.remove(indice);
                        System.out.println("Despesa paga com sucesso!");
                    } else {
                        System.out.println("Saldo insuficiente.");
                    }

        }
        }
        }
    }
