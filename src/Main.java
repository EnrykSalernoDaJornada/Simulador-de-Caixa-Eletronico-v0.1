//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

void main() {
    Scanner leitor = new Scanner(System.in);
    // informaçoes de User's
    String user1 = "Pedro Silva";
    int senhaDeUsuario = 123;
    int numeroDaConta = 12345678;
    double saldoEmConta = 1000;

    int menuPrincipal = -1;
    
    boolean verificationDeRespostaInicial = false;

    do {
      


        try {


            IO.println("===MENU INICIAL===");//Menu inicial
            IO.println("1.Entrar na Conta");// Leva para subMenu area de login
            IO.println("2.Depositar Dinheiro");//leva para areia rapida de deposito
            IO.println("4.Reiniciar Sistema");// reinicia o sistema e volta para o inicio

            menuPrincipal = leitor.nextInt();
            leitor.nextLine();
            if (menuPrincipal < 1 || menuPrincipal > 4) {
                IO.println("Digite um Número valido.");

            } else {
                verificationDeRespostaInicial = true;
            }
        } catch (InputMismatchException e) {
            // Aparece se digitar letras ou símbolos (ex.: "abc")
            IO.println("Entrada inválida! Digite apenas números.");
            leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//

        }
        int maxDeTentativasConta = 3;
        int tentativasUsadasConta = 0;
        int maxDeTentativasSenha = 3;
        int tentativasUsadasSenha = 0;
        switch (menuPrincipal) {//switch 1 MENU INICIAL

            case 1://1.Entrar na Conta - subMenu area de login

                boolean noSubmenu = true;
                boolean sessaoDigiteConta = false;
                boolean contaCorreta=false;
                pausar(500);
                IO.println("Digite Sua Conta:");


                  do {
                      try {
                      while (tentativasUsadasConta < maxDeTentativasConta){

                              int conta = leitor.nextInt();
                              tentativasUsadasConta++;

                              if (conta == numeroDaConta) {
                                  contaCorreta= true;
                                  sessaoDigiteConta =false;
                                  break;
                              }

                                  int restantesConta = maxDeTentativasConta - tentativasUsadasConta;
                                  IO.println("Conta Inválida! Restam (" + restantesConta + ") tentativas!");

                          if (restantesConta > 0) {
                              System.out.println("Digite a Conta Novamente:");
                          } else {
                              sessaoDigiteConta = false;
                          }
                      }
                      } catch (InputMismatchException e) {
                          // Aparece se digitar letras ou símbolos (ex.: "abc")
                          IO.println("Entrada inválida! Digite apenas números.");
                          leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                          verificationDeRespostaInicial = false;
                          sessaoDigiteConta = true;
                      }
                   } while (sessaoDigiteConta);

                  boolean senhaCorreta = false;

                  while (contaCorreta && tentativasUsadasSenha < maxDeTentativasSenha) {
                      try {
                      IO.println("Digite Sua Senha:");

                          int senha = leitor.nextInt();
                          tentativasUsadasSenha++;

                          if (senha == senhaDeUsuario) {
                              senhaCorreta = true;
                              break;
                          }

                          int restantesSenha = maxDeTentativasSenha - tentativasUsadasSenha;
                          IO.println("Senha Inválida! Restam (" + restantesSenha + ") tentativas!");
                      if (restantesSenha > 0) {
                          System.out.println("Digite a Senha Novamente:");
                      }

                      } catch (InputMismatchException e) {
                          // Aparece se digitar letras ou símbolos (ex.: "abc")
                          IO.println("Entrada inválida! Digite apenas números.");
                          leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//


                      }
                 }

                  if (!senhaCorreta) {
                      pausar(500);
                      IO.println("fale com um atendente.");
                      verificationDeRespostaInicial = false;



                 } else {
                    int opcaoConta;
                    while (noSubmenu) { // informaçoes da conta iniciada

                        IO.println("Olá, " + user1);
                        IO.println("1.Consultar Saldo");
                        IO.println("2.Depositar Dinheiro");
                        IO.println("3.Sacar Dinheiro");
                        IO.println("4.Finalizar");


                        opcaoConta = leitor.nextInt();
                        leitor.nextLine();
                        if (opcaoConta < 1 || opcaoConta > 4) {
                            IO.println("Digite um Número valido.");
                            verificationDeRespostaInicial = false;

                        } else {
                            verificationDeRespostaInicial = true;
                        }


                        switch (opcaoConta) {  //switch 2  AREA DE USER'S
                            case 1:

                                IO.println("Saldo em conta R$" + saldoEmConta);
                                pausar(500);
                                break;

                            case 2://2.Depositar Dinheiro

                                try {
                                    IO.println("Informe-me o valor a ser depositado:");
                                    double valorDepositado = leitor.nextDouble();
                                    while (valorDepositado <= 0) {
                                        IO.print("Valor inválido! Digite um valor acima de 0: ");
                                        valorDepositado = leitor.nextDouble();

                                    }
                                    saldoEmConta += valorDepositado;
                                    IO.println("Você depositou R$" + valorDepositado);
                                    IO.println("Saldo Atual é R$" + saldoEmConta);

                                } catch (InputMismatchException e) {
                                    // Aparece se digitar letras ou símbolos (ex.: "abc")
                                    IO.println("Entrada inválida! Digite apenas números.");
                                    leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                                    verificationDeRespostaInicial = false;
                                }


                                break;
                            case 3:
                                try {
                                    IO.println("Saldo Atual R$" + saldoEmConta);
                                    IO.println("Informe o valor a ser sacado:");
                                    double valorRetirado = leitor.nextDouble();


                                    if (valorRetirado <= saldoEmConta && valorRetirado > 0) {
                                        saldoEmConta -= valorRetirado; // Só desconta se passar na verificação
                                        IO.println("Saque realizado! Novo saldo: R$ " + saldoEmConta);
                                    } else {
                                        IO.println("Saldo insuficiente ou valor inválido! Seu saldo é: R$ " + saldoEmConta);
                                    }
                                } catch (InputMismatchException e) {
                                    // Aparece se digitar letras ou símbolos (ex.: "abc")
                                    IO.println("Entrada inválida! Digite apenas números.");
                                    leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                                    verificationDeRespostaInicial = false;
                                }
                                break;
                            case 4:
                                IO.println("Carregando...");
                                pausar(1500);
                                IO.println("sessão finalizada,Obrigado por escolher nosso Banco!!");
                                pausar(2000);

                                noSubmenu = false;
                                verificationDeRespostaInicial = false;
                                break;

                            default:
                                IO.println("Opção inválida!");
                                break;


                        } //termina o switch 2

                    }
                }

                break;

            case 2: //2.Depositar Dinheiro (menu inicial)

                boolean informeNumeroDaConta = false;
                boolean contaCorretaInicial = false;
                int numeroDaContaParaDeposito;
                int maxDeTentativasContaDepositoInicial = 3;
                int tentativasUsadasContaDepositoInicial = 0;


                IO.println("---Informe o Numero da Conta:---");
                do {

                    try {

                        while (tentativasUsadasContaDepositoInicial < maxDeTentativasContaDepositoInicial) {
                            numeroDaContaParaDeposito = leitor.nextInt();
                            tentativasUsadasContaDepositoInicial++;

                            if (numeroDaContaParaDeposito == numeroDaConta) {
                                contaCorretaInicial = true;
                                break;
                            }


                            int restantesContaDepositoInicial = maxDeTentativasContaDepositoInicial - tentativasUsadasContaDepositoInicial;


                            IO.println("Conta Inválida! Restam (" + restantesContaDepositoInicial + ") tentativas!");
                            pausar(500);
                            IO.println("Digite uma Conta Valida!:");

                        }
                        if (!contaCorretaInicial) {

                            IO.println("fale com um atendente.");
                            verificationDeRespostaInicial = false;
                            pausar(500);
                            IO.println("voltando para menu inicial!");
                            pausar(500);
                            break;


                        } else {
                            do {
                                try {

                                    
                                    IO.println("Informe-me o valor a ser depositado:");
                                    double valorDepositado = leitor.nextDouble();
                                    if (valorDepositado <= 0) {
                                        IO.println("Valor inválido! Digite um valor acima de 0: ");
                                        valorDepositado = leitor.nextDouble();
                                    }
                                    saldoEmConta += valorDepositado;
                                    IO.println("Depositado realizado com Sucesso!");
                                    IO.println("Valor: R$" + valorDepositado);
                                    IO.println("Conta Depositada: " + user1);
                                    IO.println("seção finalizada...");
                                    IO.println("voltando a menu inicial...");
                                    pausar(2000);
                                    verificationDeRespostaInicial = false;
                                    informeNumeroDaConta = true;
                                    break;


                                } catch (InputMismatchException e) {
                                    // Aparece se digitar letras ou símbolos (ex.: "abc")
                                    IO.println("Entrada inválida! Digite apenas números.");
                                    leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                                    

                                }

                            } while (false);
                        }

                    } catch (InputMismatchException e) {
                        // Aparece se digitar letras ou símbolos (ex.: "abc")
                        IO.println("Entrada inválida! Digite apenas números.");
                        leitor.nextLine(); // OBRIGATÓRIO: limpa a letra errada que ficou presa no Scanner//
                    }

                }
                while (!informeNumeroDaConta);


                break;


            // } else {
            //   System.out.println("---Número de Conta NÃO encontrado!---");
            //    System.out.println("--tente novamente!--");


            //  }

            case 4://4.Finalizar (menu inicial)
                IO.println("Carregando...");
                IO.println("Sistema Reiniciando");
                pausar(2000);
               
                verificationDeRespostaInicial = false;
                break;

            default:
                IO.println("Opção inválida!");
                break;

        }


    } while (!verificationDeRespostaInicial);


}

private static void pausar(int milissegundos) {
    try {
        Thread.sleep(milissegundos);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}


   
