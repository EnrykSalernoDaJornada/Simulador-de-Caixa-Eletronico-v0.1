//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        // informaçoes de User's
        String user1 = "Pedro Silva";
        int senhaDeUsuario = 123;
        int numeroDaConta = 12345678;
        double saldoEmConta = 1000;

        int menuPrincipal= -1;
        boolean reiniciar;
        boolean verificacaoDeRespostaInicial = false;

        do {
            reiniciar = false;



            try {


                System.out.println("===MENU INICIAL===");//Menu inicial
                System.out.println("1.Entrar na Conta");// Leva para subMenu area de login
                System.out.println("2.Depositar Dinheiro");//leva para areia rapida de deposito
                System.out.println("4.Reiniciar Sistema");// reinicia o sistema e volta para o inicio

                menuPrincipal = leitor.nextInt();
                leitor.nextLine();
                if(menuPrincipal < 1 || menuPrincipal > 4){
                    System.out.println("Digite um Número valido.");
                    verificacaoDeRespostaInicial = false;

               } else {
                    verificacaoDeRespostaInicial = true;
               }
            } catch (java.util.InputMismatchException e) {
                // Aparece se digitar letras ou símbolos (ex.: "abc")
                System.out.println("Entrada inválida! Digite apenas números.");
                leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                verificacaoDeRespostaInicial = false;

            }
            int maxDeTentativasConta = 3;
            int tentativasUsadasConta = 0;
            int maxDeTentativasSenha = 3;
            int tentativasUsadasSenha = 0;
                switch (menuPrincipal) {//switch 1 MENU INICIAL

                    case 1://1.Entrar na Conta - subMenu area de login

                        boolean noSubmenu = true;
                        int restantesConta = maxDeTentativasConta - tentativasUsadasConta;
                        pausar(500);
                        System.out.println("Digite Sua Conta:");
                        while (tentativasUsadasConta < maxDeTentativasConta) {

                            int conta = leitor.nextInt();
                            tentativasUsadasConta++;




                            System.out.println("Conta Inválida! Restam (" + restantesConta + ") tentativas!");
                            System.out.println("Digite a Conta Novamente:");
                            if (restantesConta <=0) {
                                pausar(500);
                                System.out.println("fale com um atendente.");
                                verificacaoDeRespostaInicial = false;


                        }


                        }
                        boolean senhaCorreta = false;
                        while (tentativasUsadasSenha < maxDeTentativasSenha) {
                            pausar(500);
                            System.out.println("Digite Sua Senha:");
                            int senha = leitor.nextInt();
                            tentativasUsadasSenha++;

                            if (senha == senhaDeUsuario) {
                                senhaCorreta = true;
                                break;
                            }

                            int restantesSenha = maxDeTentativasSenha - tentativasUsadasSenha;
                            System.out.println("Senha Inválida! Restam (" + restantesSenha + ") tentativas!");
                            if (restantesSenha >= 3) {

                                System.out.println("Digite a Senha Novamente:");
                            }
                        }

                        if (!senhaCorreta) {
                            pausar(500);
                            System.out.println("fale com um atendente.");
                            verificacaoDeRespostaInicial = false;


                        } else {
                            int opcaoConta = -1;
                            while (noSubmenu && !reiniciar) { // informaçoes da conta iniciada

                                System.out.println("Olá, " + user1);
                                System.out.println("1.Consultar Saldo");
                                System.out.println("2.Depositar Dinheiro");
                                System.out.println("3.Sacar Dinheiro");
                                System.out.println("4.Finalizar");


                                opcaoConta = leitor.nextInt();
                                leitor.nextLine();
                                if (opcaoConta < 1 || opcaoConta > 4) {
                                    System.out.println("Digite um Número valido.");
                                    verificacaoDeRespostaInicial = false;

                                } else {
                                    verificacaoDeRespostaInicial = true;
                                }


                                switch (opcaoConta) {  //switch 2 AREA DE LOGIN E AREA DE USER'S
                                    case 1:

                                        System.out.println("Saldo em conta R$" + saldoEmConta);
                                        pausar(500);
                                        break;

                                    case 2://2.Depositar Dinheiro

                                        try {
                                            System.out.println("Informe-me o valor a ser depositado:");
                                            double valorDepositado = leitor.nextDouble();
                                            while (valorDepositado <= 0) {
                                                System.out.print("Valor inválido! Digite um valor acima de 0: ");
                                                valorDepositado = leitor.nextDouble();

                                            }
                                            saldoEmConta += valorDepositado;
                                            System.out.println("Você depositou R$" + valorDepositado);
                                            System.out.println("Saldo Atual é R$" + saldoEmConta);

                                        } catch (java.util.InputMismatchException e) {
                                            // Aparece se digitar letras ou símbolos (ex.: "abc")
                                            System.out.println("Entrada inválida! Digite apenas números.");
                                            leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                                            verificacaoDeRespostaInicial = false;
                                        }


                                        break;
                                    case 3:
                                        try {
                                            System.out.println("Saldo Atual R$" + saldoEmConta);
                                            System.out.println("Informe o valor a ser sacado:");
                                            double valorRetirado = leitor.nextDouble();


                                            if (valorRetirado <= saldoEmConta && valorRetirado > 0) {
                                                saldoEmConta -= valorRetirado; // Só desconta se passar na verificação
                                                System.out.println("Saque realizado! Novo saldo: R$ " + saldoEmConta);
                                            } else {
                                                System.out.println("Saldo insuficiente ou valor inválido! Seu saldo é: R$ " + saldoEmConta);
                                            }
                                        } catch (java.util.InputMismatchException e) {
                                            // Aparece se digitar letras ou símbolos (ex.: "abc")
                                            System.out.println("Entrada inválida! Digite apenas números.");
                                            leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                                            verificacaoDeRespostaInicial = false;
                                        }
                                        break;
                                    case 4:
                                        System.out.println("Carregando...");
                                        pausar(1500);
                                        System.out.println("sessão finalizada,Obrigado por escolher nosso Banco!!");
                                        pausar(2000);
                                        reiniciar = true;
                                        noSubmenu = false;
                                        verificacaoDeRespostaInicial = false;
                                        break;

                                    default:
                                        System.out.println("Opção inválida!");
                                        break;


                                } //termina o switch 2

                            }
                        }

                        break;

                    case 2: //2.Depositar Dinheiro (menu inicial)
                        boolean informeValorDeDeposito;
                        boolean informeNumeroDaConta;
                        boolean contaCorretaInicial = false;
                        int numeroDaContaParaDeposito;
                        int maxDeTentativasContaDepositoInicial = 3;
                        int tentativasUsadasContaDepositoInicial = 0;


                        System.out.println("---Informe o Numero da Conta:---");
                        do {

                            try {
                                informeNumeroDaConta = false;
                                while (tentativasUsadasContaDepositoInicial < maxDeTentativasContaDepositoInicial){
                                    numeroDaContaParaDeposito = leitor.nextInt();
                                tentativasUsadasContaDepositoInicial++;

                                if (numeroDaContaParaDeposito == numeroDaConta) {
                                    contaCorretaInicial = true;
                                    break;
                                }


                                int restantesContaDepositoInicial = maxDeTentativasContaDepositoInicial - tentativasUsadasContaDepositoInicial;


                                    System.out.println("Conta Inválida! Restam (" + restantesContaDepositoInicial + ") tentativas!");
                                    pausar(500);
                                    System.out.println("Digite uma Conta Valida!:");

                             }
                                if (!contaCorretaInicial) {

                                System.out.println("fale com um atendente.");
                                verificacaoDeRespostaInicial = false;
                                 pausar(500);
                                 System.out.println("voltando para menu inicial!");
                                 pausar(500);
                                break;


                             } else {
                                do {
                                    try {

                                        informeValorDeDeposito = false;
                                        System.out.println("Informe-me o valor a ser depositado:");
                                        double valorDepositado = leitor.nextDouble();
                                        if (valorDepositado <= 0) {
                                            System.out.println("Valor inválido! Digite um valor acima de 0: ");
                                            valorDepositado = leitor.nextDouble();
                                        }
                                        saldoEmConta += valorDepositado;
                                        System.out.println("Depositado realizado com Sucesso!");
                                        System.out.println("Valor: R$" + valorDepositado);
                                        System.out.println("Conta Depositada: " + user1);
                                        System.out.println("seção finalizada...");
                                        System.out.println("voltando a menu inicial...");
                                        pausar(2000);
                                        verificacaoDeRespostaInicial = false;
                                        informeNumeroDaConta = true;
                                        break;


                                    } catch (java.util.InputMismatchException e) {
                                        // Aparece se digitar letras ou símbolos (ex.: "abc")
                                        System.out.println("Entrada inválida! Digite apenas números.");
                                        leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                                        informeValorDeDeposito = false;

                                    }

                                } while (!informeValorDeDeposito);
                             }

                        } catch(java.util.InputMismatchException e){
                        // Aparece se digitar letras ou símbolos (ex.: "abc")
                        System.out.println("Entrada inválida! Digite apenas números.");
                        leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                        informeNumeroDaConta = false;
                        }

                    }
                    while (!informeNumeroDaConta) ;


                        break;











                       // } else {
                         //   System.out.println("---Número de Conta NÃO encontrado!---");
                        //    System.out.println("--tente novamente!--");


                      //  }

                            case 4://4.Finalizar (menu inicial)
                                System.out.println("Carregando...");
                                System.out.println("Sistema Reiniciando");
                                pausar(2000);
                                reiniciar = true;
                                verificacaoDeRespostaInicial = false;
                                break;

                            default:
                                System.out.println("Opção inválida!");
                                break;

                }


        } while (!verificacaoDeRespostaInicial);





    }
    private static void pausar(int milissegundos) {
        try {
            Thread.sleep(milissegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


   
