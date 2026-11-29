
/*classe abstrata para representar os produtos disponiveis / serve como base para Pastel e Bebidas */
public abstract class Produto {
    private String nome;
    private double precoFinal;
    private int estoque;

    /*Construtor da classe Produto */
    public Produto(String nome, double precoFinal, int estoque) {
        this.nome = nome;
        this.precoFinal = precoFinal;
        this.estoque = estoque; 
    }

    //retorna o nome do produto 
    public String getNome() {
        return nome;
    }

    //define o nome do produto
    public void setNome(String nome) {
        this.nome = nome;
    }

    //retorna o preco final do produto
    public double getPrecoFinal() {
        return precoFinal;
    }

    //define o preco final do produto
    public void setPrecoFinal(double precoFinal) {
        this.precoFinal = precoFinal;
    }

    //retorna a quantidade em estoque
    public int getEstoque() {
        return estoque;
    }

    //define a quantidade em estoque
    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    /*metodo para realizar a venda de uma determinada quantidade do produto, atualizando o estoque */
    public void vender(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida!");
        } else if (this.estoque >= quantidade) {
            this.setEstoque(this.getEstoque() - quantidade);
            System.out.println("Venda realizada!");
        } else {
            System.out.println("Estoque insuficiente " + this.getEstoque());
        }
    }

    // metodo abstrato que deve ser implementado pelas subclasses para calcular o valor final.
    public abstract double valorFinal();
}