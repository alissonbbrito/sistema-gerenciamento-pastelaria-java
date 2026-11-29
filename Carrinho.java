import java.util.ArrayList;
import java.util.Locale;

/*classe responsavel por gerir o carrinho de compras do usuario, permitindo adicionar, 
remover, listar e finalizar itens   */
public class Carrinho {

    private ArrayList<Produto> itens;


    //construtor que inicializa a lista de itens do carrinho
    public Carrinho() {
        itens = new ArrayList<>();
    }

    /*adiciona um produto ao carrinho, verificando se ha estoque disponivel */
    public boolean adicionarItem(Produto produto) {
        int quantidadeNoCarrinho = 0;

        //conta quantas vezes o produto ja esta presente no carrinho
        for (Produto item : itens) {
            if (item == produto) {
                quantidadeNoCarrinho++; 
            }
        }

        //valida se a quantidade de itens no carrinho ultrapassa o estoque disponivel
        if (quantidadeNoCarrinho >= produto.getEstoque()) {

            //se a quantidade de itens no carrinho for maior ou igual ao estoque, exibe mensagem de erro e nao adiciona o produto
            System.out.println("Estoque insuficiente!");
            return false; //interrompe a adicao do produto ao carrinho e retorna false
        }
        //adiciona o produto ao carrinho e retorna true
            itens.add(produto);
            return true;    
    }

    // exibe os itens presentes no carrinho e o valor total 
    public void exibirItens() {

        if (itens.isEmpty()) {
            System.out.println("Seu carrinho está vazio!");
            return;
        }

        for (int i = 0; i < itens.size(); i++) {
            Produto produto = itens.get(i);
            System.out.println(
                    (i + 1) + " - " + produto.getNome()
                            + " | R$ " + String.format(Locale.forLanguageTag("pt-BR"), "%.2f", produto.valorFinal())
            );
        }

        System.out.println("Total: R$ " + String.format("%.2f", calcularTotal()));
    }

    //remove um item do carrinho com base no numero de indice na listagem
    public void removerItem(int numeroItem) {

        if (numeroItem >= 1 && numeroItem <= itens.size()) {
            itens.remove(numeroItem - 1);
            System.out.println("Produto removido!");
        } else {
            System.out.println("Opção inválida!");
        }
    }

    //calcula o valor total dos itens presentes no carrinho
    public double calcularTotal() {

        double total = 0;

        //soma o valor final de cada produto no carrinho
        for (Produto produto : itens) {
            total += produto.valorFinal(); //soma  o valor final do produto ao total
        }

        return total;
    }

    //esvazia completamente o carrinho
    public void limparCarrinho() {
        itens.clear();
        System.out.println("Carrinho esvaziado!");
    }

    //finaliza a venda, dando baixa no estoque de cada produto e limpando o carrinho 
    public void finalizarVenda(){
        for (Produto produto : itens) {
        produto.vender(1);
        }

        itens.clear();
    }

    //verifica se o carrinho esta vazio
    public boolean estaVazio() {
        return itens.isEmpty();
    }
}
