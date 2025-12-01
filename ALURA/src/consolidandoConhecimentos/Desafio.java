package consolidandoConhecimentos;

import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);   //Isso é uma função que recebe o input do usuario
        int opcao;
        double saldo, receber, retirada;
        String trabalho, nome, vazio;
        String pular = " ";
        String Menu1 = """
                --------Menu--------
                [1] Login
                [2] Sair do programa
                Escolha a opção:""";
        String Menu2= """
                [1] Ver seus dados
                [2] Alterar dados
                [3] Consultar saldos
                [4] Receber valor
                [5] Transferir valor
                [6] Sair
                Opção:""";
        String alterarDados = """
                **************MENU**************
                [1] Mudar o nome
                [2] Mudar Trabalho
                [3] Voltar para o Menu principal""";

        //Início
        while(true){
            System.out.println(Menu1);
            opcao = leitura.nextInt(); //Recebe o input do Usuário


            if (opcao == 1) {
                System.out.println("-------Cadastro-------");
                vazio = leitura.nextLine(); //Isso evita que o gatchar da opção em cima

                //Aqui vc coloca o nome do Usuário
                System.out.println("Nome:");
                nome = leitura.nextLine();

                // Aqui vc coloca o trabalho do Usuário
                System.out.println("Trabalho:");
                trabalho = leitura.nextLine();

                // Aqui vc coloca o saldo do Usuário
                System.out.println("Saldo da conta:");
                saldo = leitura.nextInt();
                System.out.println("Cadastro realizado com sucesso!");

                //Aqui ele vai ficar repetindo o menu toda hora até o usuário querer sair
                while (true) {
                    System.out.println("===========MENU===========");
                    System.out.println("Olá " + nome + "!");    //Aqui ele mostra "Olá (Nome do Usuário)
                    System.out.println(pular);  //Aqui ele da um espaço

                    System.out.println(Menu2);
                    opcao = leitura.nextInt();  //Aqui ele recebe o valor que o usuário escolher do menu

                    //Aqui mostra os dados do Usuário
                    if (opcao == 1) {

                        System.out.println("-------------------------");
                        System.out.println("Dados do Cliente:");
                        System.out.println(pular);  //Aqui ele da um espaço
                        System.out.println("Nome:   " + nome);  //Aqui mostra o Nome
                        System.out.println("Trabalho:   " + trabalho);  //Aqui mostra o trabalho
                        System.out.println("Saldo inicial:  " + saldo); //Aqui mostra o saldo
                        System.out.println("-------------------------");
                        System.out.println(pular);

                    } else if (opcao == 2) {
                        while (true) {
                            System.out.println(alterarDados);
                            opcao = leitura.nextInt();

                            if (opcao == 1) {
                                vazio = leitura.nextLine();

                                System.out.println("Atualizar Nome: ");
                                nome = leitura.nextLine();
                                System.out.println("Nome atualizado com sucesso!");

                            } else if (opcao == 2) {
                                vazio = leitura.nextLine();

                                System.out.println("Atualizar Emprego:");
                                trabalho = leitura.nextLine();
                                System.out.println("Emprego atualizado com sucesso!");
                            } else if (opcao == 3) {

                                System.out.println("voltando para o menu principal!");
                                break;

                            } else {
                                System.out.println("Essa opção não existe! Tente novamente!");
                            }
                        }
                    } else if (opcao == 3) {    //Aqui vai mostrar o Saldo atual do usuário

                        System.out.println("Seu saldo atual é: " + saldo);

                    } else if (opcao == 4) {    /* Aqui o Usuário recebe um "pix"
                                                   (Ele escolhe quanto vai receber no pix)  */

                        System.out.println("Quanto de valor vc vai receber?");
                        receber = leitura.nextDouble(); //Recebe o valor do escolhido do pix que ele vai receber
                        saldo = saldo + receber;    //Aqui vai fazer uma soma do saldo dele e o pix que ele escolheu ex: saldo(1000) + receber(500) = saldo(1500)
                        System.out.println("Saldo atualizado com sucesso! Saldo atual é: " + saldo);    //Aqui mostra o saldo atualizado
                        System.out.println(pular);  //Aqui ele da um espaço

                    } else if (opcao == 5) {    //Aqui ele faz um pix
                        while(true) {
                            System.out.println("Quanto vc deseja transferir?");
                            retirada = leitura.nextDouble(); //Recebe o valor do escolhido para fazer o pix

                            if (retirada >= saldo) {
                                /* aqui valida se o usuário consegue fazer um pix ex: Se ele quiser fazer uma retirada de R$1000
                                   e ele só tiver R$800 ele não consegue fazer o pix mas se ele tiver R$2000 ai ele consegue fazer o pix */
                                System.out.println("Não é possivel retirar esse dinheiro! Tente um valor menor");

                            } else {
                                saldo = saldo - retirada; //Aqui faz subtração do saldo dele com o pix ex: saldo(1000) - retirada(800) = saldo(200)
                                System.out.println("Saldo atualizado com sucesso! Saldo atual é: " + saldo); //Aqui mostra o saldo atualizado que seria R$200
                                System.out.println(pular);  //Aqui ele da um espaço
                                break;
                            }
                        }
                    } else if (opcao == 6) {

                        System.out.println("Saindo da conta....."); //Aqui é uma mensagem dizendo que está saindo da conta
                        break;
                    } else { //Aqui ele vai retornar uma mensagem dizendo para o usuario que o número escolhi não existe
                        System.out.println("Essa opção não existe! Tente novamente!");
                    }
                }
            } else if (opcao == 2) {

                System.out.println("Saindo do programa....."); // mostra uma mensagem dizendo que está saindo da conta
                break;
            }else{  //Aqui ele vai retornar uma mensagem dizendo para o usuario que o número escolhi não existe
                System.out.println("Essa opção não existe! Tente novamente!");
            }
        }
    }
}
