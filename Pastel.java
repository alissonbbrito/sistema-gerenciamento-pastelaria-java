/*classe para informar os pasteis disponiveis, herdando da superclasse Produto */

public class Pastel extends Produto {
    
    //array immplementado para definir os pasteis disponiveis e o preco
    private static Pastel[] pastel = {
        new Pastel("REIQUEIJÃO ", 17.00, 100),
        new Pastel("TÁ CHOVENDO FRANGO ", 23.00, 100),
        new Pastel("CALMA, CALABRESO ", 18.00, 100),
        new Pastel("BACONZITOS ", 25.00, 100),
        new Pastel("ITALIANO ", 20.00, 100)
    };

    //retorna o array de pasteis disponiveis
    public static Pastel[] getPastel() {
        return pastel;
    }

    // construtor da classe Pastel
    public Pastel(String nome, double precoFinal, int estoque) {
        super(nome, precoFinal, estoque);
    }

    //retorna o valor final do pastel
    @Override
    public double valorFinal() {
        return getPrecoFinal();
    }
}