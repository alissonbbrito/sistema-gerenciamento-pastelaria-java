import java.util.Scanner;

/*classe principal que contem o metodo main e gera a interface grafica para o usuario */
public class Principal {
    public static void main(String[] args) {
        int escolhaMenu = -1;
        int escolhaBebida = -1;
        int escolhaPastel = -1;
        int escolhaCarrinho = -1;
        int numItem = -1;
        int confirmacao = -1;
        int formaPagamento = -1;

        //acessa os arrays de produtos disponiveis
        Pastel[] pastel = Pastel.getPastel();
        Bebidas[] bebidas = Bebidas.getBebidas();
        Carrinho carrinho = new Carrinho();

        Scanner leia = new Scanner(System.in);

        //o menu principal se repete enquanto o usuario nao digitar 0 para encerrar o programa
        while (escolhaMenu != 0){
            escolhaBebida = -1;
            escolhaPastel = -1;
            escolhaCarrinho = -1;
            confirmacao = -1;
            formaPagamento = -1;
            System.out.println(" ");
            System.out.println("---------- C A R D Á P I O ----------");
            System.out.println("1 - BEBIDAS");
            System.out.println("2 - PASTEIS");
            System.out.println("3 - CONSULTAR CARRINHO");
            System.out.println("0 - ENCERRAR PROGRAMA");
            System.out.println("-------------------------------------");

            System.out.println();
            System.out.print("Escolha uma opção: ");
            /* le a nova escolha; se for 0, o programa encerra, caso contrario,
             entra no switch case para tratar a escolha do usuario */
            escolhaMenu = leia.nextInt(); 

            System.out.println();

            switch (escolhaMenu) {

                case 1: //menu de Bebidas
                    System.out.println("1 - Escolha a bebida: ");

                    while (escolhaBebida != 0) {

                        System.out.println(" ");
                        System.out.println("---------- B E B I D A S ----------");
                        System.out.println("1 - ÁGUA (250ML) - R$ 3,00");
                        System.out.println("2 - ÁGUA COM GÁS (250ML) - R$ 4,00");
                        System.out.println("3 - COCA COLA (350ML) - R$ 6,00");
                        System.out.println("4 - COCA COLA ZERO (350ML) - R$ 6,00");
                        System.out.println("5 - PEPSI (350ML) - R$ 5,00");
                        System.out.println("6 - SUCO DE LARANJA (500ML) - R$ 10,00");
                        System.out.println("7 - CALDO DE CANA (300ML) - R$ 8,00");
                        System.out.println("0 - SAIR");
                        System.out.println("-----------------------------------");

                        System.out.println();
                        System.out.print("Escolha uma opção: ");
                        escolhaBebida = leia.nextInt();

                        //adiciona a bebida escolhida no carrinho
                        switch (escolhaBebida) {
                            case 1:
                                if(carrinho.adicionarItem(bebidas[0])){ 
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 2:
                                if (carrinho.adicionarItem(bebidas[1])){ 
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 3:
                                if(carrinho.adicionarItem(bebidas[2])){
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 4:
                                if (carrinho.adicionarItem(bebidas[3])){ 
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 5:
                                if (carrinho.adicionarItem(bebidas[4])){ 
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 6:
                                if (carrinho.adicionarItem(bebidas[5])){ 
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 7:
                                if (carrinho.adicionarItem(bebidas[6])){ 
                                    System.out.println("Bebida adicionada ao carrinho!");
                                }
                                break;
                            case 0:
                                System.out.println("SAINDO...");
                                System.out.println("");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                                break;
                        }
                    }
                    break;

                case 2: //menu Pastel
                    System.out.println("2 - Escolha o sabor o pastel: ");

                    while (escolhaPastel != 0) {

                        System.out.println(" ");
                        System.out.println("---------- P A S T É I S ------------");
                        System.out.println("1 - REIQUEIJÃO (MUÇARELA, PROVOLONE, PARMESÃO e REQUEIJÃO CREMOSO) - R$ 15,00");
                        System.out.println("2 - TÁ CHOVENDO FRANGO(FRANGO DESFIADO, MUÇARELA, MILHO E REQUEIJÃO CREMOSO) - R$ 22,00");
                        System.out.println("3 - CALMA, CALABRESO (CALABRESA, MUÇARELA, CEBOLA E ORÉGANO) - R$ 18,00");
                        System.out.println("4 - BACONZITOS (BACON, MUÇARELA E REQUEIJÃO CREMOSO) - R$ 25,00");
                        System.out.println("5 - ITALIANO (MUÇARELA, PRESUNTO, TOMATE, AZEITONA E ORÉGANO) - R$ 20,00");
                        System.out.println("0 - SAIR");
                        System.out.println("--------------------------------------");

                        System.out.println();
                        System.out.print("Escolha uma sabor: ");
                        escolhaPastel = leia.nextInt();

                        //adiciona o pastel escolhido no carrinho
                        switch (escolhaPastel) {
                            case 1:
                                if(carrinho.adicionarItem(pastel[0])){ 
                                    System.out.println(pastel[0].getNome() + " adicionado com sucesso!");
                                }
                                break;
                            case 2:
                                if (carrinho.adicionarItem(pastel[1])){ 
                                System.out.println(pastel[1].getNome() + " adicionado com sucesso!");
                                }
                                break;
                            case 3:
                                if(carrinho.adicionarItem(pastel[2])){ 
                                System.out.println(pastel[2].getNome() + " adicionado com sucesso!");
                                }
                                break;
                            case 4:
                                if(carrinho.adicionarItem(pastel[3])){ 
                                System.out.println(pastel[3].getNome() + " adicionado com sucesso!");
                                }
                                break;
                            case 5:
                                if (carrinho.adicionarItem(pastel[4])){ 
                                System.out.println(pastel[4].getNome() + " adicionado com sucesso!");
                                }
                                break;
                            case 0:
                                System.out.println("SAINDO...");
                                System.out.println("");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                                break;
                        }
                    }

                    break;

                case 3: //menu do carrinho
                    
                    carrinho.exibirItens();
                  
                    while (escolhaCarrinho != 0) {

                        System.out.println(" ");
                        System.out.println("---------- C A R R I N H O ----------");
                        System.out.println("1 - VOLTAR AO CARDÁPIO");
                        System.out.println("2 - REMOVER ITEM");
                        System.out.println("3 - ESVAZIAR CARRINHO");
                        System.out.println("4 - FINALIZAR PEDIDO");
                        System.out.println("0 - SAIR DO CARRINHO");
                        System.out.println("--------------------------------------");
                        System.out.print("Escolha uma opção: ");
                        System.out.println(" ");
                        escolhaCarrinho = leia.nextInt();

                        switch (escolhaCarrinho) {
                            case 1: //voltar ao cardapio
                                System.out.println("Voltando para o cardápio...");
                                escolhaCarrinho = 0;
                                break;
                            case 2: // remover item especifico
                                if (carrinho.estaVazio()) {
                                    System.out.println("Seu carrinho está vazio!");
                                    break;
                                }else{
                                    carrinho.exibirItens();

                                    System.out.println("Qual item deseja remover?");
                                    numItem = leia.nextInt();

                                    carrinho.removerItem(numItem);
                                }
                                break;
                            case 3: //esvaziar o carrinho por completo
                                if (carrinho.estaVazio()) {
                                    System.out.println("Seu carrinho está vazio! ");
                                }else{
                                    System.out.println("Tem certeza de que deseja excluir todos os produtos selecionados?");
                                    System.out.println("1 - SIM, ESVAZIAR CARRINHO");
                                    System.out.println("2 - NÃO, MANTER PRODUTOS");
                                    confirmacao = leia.nextInt();

                                    if (confirmacao == 1) {
                                         carrinho.limparCarrinho();

                                    }else if (confirmacao == 2) {
                                        System.out.println("Operação cancelada! Seus produtos foram mantidos.");

                                    }else{
                                        System.out.println("Informe uma opção válida");
                                    }
                                }
                                break;

                            case 4: //finalizar o pedido e escolher a forma de pagamento
                                if (carrinho.estaVazio()) {
                                    System.out.println("Seu carrinho está vazio");
                                    break;
                                }

                                carrinho.exibirItens();

                                System.out.println("---------- F O R M A D E P A G A M E N T O ----------");
                                System.out.println("1 - DINHEIRO");
                                System.out.println("2 - PIX");
                                System.out.println("3 - CARTÃO");
                                System.out.println("0 - Cancelar pagamento");
                                System.out.println("------------------------------------------------------");
                                System.out.println("Escolha a forma de pagamento: ");
                                formaPagamento = leia.nextInt();
                                

                                //trata a forma de pagamento escolhida pelo usuario
                                switch (formaPagamento) {
                                    case 1:
                                        System.out.println("Pagamento realizado com dinheiro");
                                        carrinho.finalizarVenda();
                                        escolhaCarrinho = 0;
                                        break; // o break encerra o switch para não exxecutar os outros cases
                                    case 2:
                                        System.out.println("Pagamento realizado via PIX");
                                        carrinho.finalizarVenda();
                                        escolhaCarrinho = 0;
                                        break;
                                    case 3:
                                        System.out.println("Pagamento realizado com cartão");
                                        carrinho.finalizarVenda();
                                        escolhaCarrinho = 0;
                                        break;
                                    case 0:
                                        System.out.println("Pagamento cancelado!");
                                        break;                              
                                    default: //executado caso nenhuma das opcoes seja escolhida
                                        System.out.println("Informe uma opção de pagamento válida!");
                                        break;
                                }
                                break;

                            default:
                                System.out.println("Opção inválida");
                                break;
                        }
                    }
            } 
        }
        leia.close();
    }
}