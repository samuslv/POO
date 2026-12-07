package cartas;

import motor.ContextoJogo;

public class CartaSimples extends CartaBase {
    public CartaSimples(String cor, int numero) {//>1
        super(cor, String.valueOf(numero));//<2
    }

    @Override
    public String getDescricao() {
        return "Carta Simples";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        // Carta simples não possui efeito adicional
    }
}