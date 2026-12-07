package cartas;

public abstract class CartaBase implements Carta {
    private String cor;
    private String simbolo;

    public CartaBase(String cor, String simbolo) { //>2
        this.cor = cor;
        this.simbolo = simbolo;
    }

    @Override
    public String getCor() {
        return cor; 
    }

    @Override
    public String getSimbolo() {
        return simbolo;
    }

    @Override
    public boolean podeSerJogadaSobre(Carta cartaTopo) {//>2
        return this.cor.equalsIgnoreCase(cartaTopo.getCor())
            || this.simbolo.equalsIgnoreCase(cartaTopo.getSimbolo());
    }

    @Override
    public String toString() {
        return "[" + simbolo + " - " + cor + "] (" + getDescricao() + ")";
    }
}