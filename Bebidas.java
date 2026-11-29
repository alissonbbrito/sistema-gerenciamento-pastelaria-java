
/*classe para informar as bebidas disponiveis, herdando da superclasse Produto */
public class Bebidas extends Produto{

    //array immplementado para definir as bebidas disponiveis e o preco

     private static Bebidas[] bebidas = {
            new Bebidas("ÁGUA (250ML)", 3.00, 30),
            new Bebidas("ÁGUA COM GÁS (250ML)", 4.00, 30),
            new Bebidas("COCA COLA (350ML)", 6.00, 30),
            new Bebidas("COCA COLA ZERO (350ML)", 6.00, 30), 
            new Bebidas("PEPSI (350ML)", 5.00, 20),
            new Bebidas("SUCO DE LARANJA (500ML)", 10.00, 20),
            new Bebidas("CALDO DE CANA (300ML)", 8.00, 20)
    };

    //retorna o array de bebidas disponiveis
    public static Bebidas[] getBebidas() {
        return bebidas;
    }

    // construtor da classe Bebidas
    public Bebidas(String nome, double precoFinal, int estoque) {
        super(nome, precoFinal, estoque);
    }
    
    // retorna o valor final da bebida
    @Override
    public double valorFinal() {
        return getPrecoFinal();
    }
}
