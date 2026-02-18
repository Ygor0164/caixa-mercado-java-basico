package Project;

import java.util.Scanner;

public class caixaMercadoJavaBasico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcaoMenu = -1;
        int codigoProduto = 0;
        double total = 0;
        double dinheiro = 0;
        int quantidadeItens = 0;

        while (opcaoMenu != 0) {
            System.out.println("=== CAIXA DO MERCADO ===");
            System.out.println("1 - Registrar compra");
            System.out.println("2 - Ver total");
            System.out.println("3 - Pagar");
            System.out.println("4 - Cancelar");
            System.out.println("0 - Sair");
            System.out.println("==========================");
            opcaoMenu = sc.nextInt();

            switch (opcaoMenu) {

                //registrar compra
                case 1: {
                    int opcaoProduto = -1;
                    do {
                        System.out.println("--- PRODUTOS ---");
                        System.out.println("1 Arroz - 25.00");
                        System.out.println("2 Feijão - 10.00");
                        System.out.println("3 Macarrão - 8.50");
                        System.out.println("4 Refrigerante - 7.00");
                        System.out.println("0 Finalizar");
                        codigoProduto = sc.nextInt();
                        switch (codigoProduto) {
                            case 1: {
                                System.out.println("Produto adicionado com sucesso");
                                total += 25.00;
                                quantidadeItens += 1;
                            }
                            break;
                            case 2: {
                                System.out.println("Produto adicionado com sucesso");
                                total += 10.00;
                                quantidadeItens += 1;
                            }
                            break;
                            case 3: {
                                System.out.println("Produto adicionado com sucesso");
                                total += 8.50;
                                quantidadeItens += 1;
                            }
                            break;
                            case 4: {
                                System.out.println("Produto adicionado com sucesso");
                                total += 7.00;
                                quantidadeItens += 1;
                            }
                            break;
                            case 0: {
                                System.out.println("Compra finalizada");
                                opcaoProduto = 0;

                            }
                            break;
                            default: {
                                System.out.println("Opcao invalida");
                            }
                        }
                    } while (opcaoProduto != 0);

                }
                break;

                //ver total
                case 2: {
                    if (total <= 0) {
                        System.out.println("Nenhum produto cadastrado");
                    } else {
                        System.out.println("Itens: " + quantidadeItens);
                        System.out.println("Total: " + total);
                    }


                }
                break;

                //pagar
                case 3: {
                    System.out.println("-----FORMA DE PAGAMENTO-----");
                    System.out.println("1-CREDITO");
                    System.out.println("2-DEBITO");
                    System.out.println("3-DINHEIRO");
                    System.out.println("4-SAIR");
                    int pagamento = sc.nextInt();
                    if (total != 0) {
                        switch (pagamento) {
                            //cartao credito
                            case 1: {
                                String resp;
                                total = total + 3.00;
                                System.out.println("O valor da sua compra e de: " + total + " |Foram adicionado 3.00 reais de taxa.");
                                System.out.println("Pagamento: " + total);
                                System.out.println("Quantidade: " + quantidadeItens);
                                System.out.println("Deseja Pagar? [Sim/Nao]");
                                resp = sc.next();
                                if (resp.equalsIgnoreCase("sim")) {
                                    System.out.println("pagamento realizado sucesso");
                                    System.out.println("Total pago: " + total);
                                    System.out.println("Resumo da compra: ");
                                    for (int i = 1; i <= quantidadeItens; i++) {
                                        System.out.println("Quantidade " + i + ": Registrado");
                                    }
                                    total = 0;
                                    quantidadeItens = 0;
                                } else {
                                    System.out.println("pagamento cancelado");
                                    total = total - 3.00;
                                }


                            }
                            break;
                            //cartao debito
                            case 2: {
                                String resp;
                                System.out.println("Deseja Pagar? [Sim/Nao]");
                                resp = sc.next();
                                if (resp.equalsIgnoreCase("sim")) {
                                    System.out.println("Pagamento feito com sucesso");
                                    System.out.println("Total pago: " + total);
                                    System.out.println("Resumo da compra: ");
                                    for (int i = 1; i <= quantidadeItens; i++) {
                                        System.out.println("Quantidade " + i + ": Registrado");
                                    }
                                    total = 0.00;
                                    quantidadeItens = 0;
                                } else {
                                    System.out.println("Pagamento cancelado");
                                }

                            }
                            break;
                            //dinheiro
                            case 3: {
                                String resp;
                                System.out.println("Deseja Pagar? [Sim/Nao]");
                                resp = sc.next();
                                if (resp.equalsIgnoreCase("sim")) {
                                    System.out.println("Qual a quantia dedinheiro para paga? ");
                                    dinheiro = sc.nextDouble();
                                    if (dinheiro == total) {
                                        System.out.println("Pagamento feito com sucess");
                                        System.out.println("Total pago: " + total);
                                        System.out.println("Resumo da compra: ");
                                        for (int i = 1; i <= quantidadeItens; i++) {
                                            System.out.println("Quantidade " + i + ": Registrado");
                                        }
                                        total = 0.00;
                                        quantidadeItens = 0;
                                    } else if (dinheiro < total) {
                                        System.out.println("Pagamento nao realizado");
                                    } else if (dinheiro > total) {
                                        total = dinheiro - total;
                                        System.out.println("Pagamento feito com sucesso");
                                        System.out.println("Seu troco e: " + total);
                                        System.out.println("Total pago: " + total);
                                        System.out.println("Resumo da compra: ");
                                        for (int i = 1; i <= quantidadeItens; i++) {
                                            System.out.println("Quantidade " + i + ": Registrado");
                                        }
                                        total = 0;
                                        quantidadeItens = 0;
                                    }
                                } else {
                                    System.out.println("Pagamento cancelado");
                                }
                            }
                        }


                    } else {
                        System.out.println("Pagamento Bloqueado");
                    }

                }
                break;

                //cancelar
                case 4: {
                    if (quantidadeItens > 0) {
                        System.out.println("Sua compra foi cancelada com sucesso");
                        quantidadeItens = 0;
                        total = 0;
                    } else {
                        System.out.println("Nao ha compra pra cancelar");
                    }

                }
                break;

                //sair
                case 0: {
                    System.out.println("Sistema encerrado");
                }
                break;

                default: {
                    System.out.println("Opcao invalida. ");
                }

            }
        }


    }


}



