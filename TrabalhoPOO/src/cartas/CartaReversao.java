package cartas;

import motor.ContextoJogo;

public class CartaReversao extends CartaBase {
    public CartaReversao(String cor) {
        super(cor, "R");
    }

    @Override
    public String getDescricao() {
        return "Reversão: inverte o sentido do jogo";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        contexto.inverterSentido();// <1
        System.out.println("-> EFEITO: O sentido do jogo foi invertido!");
    }
}