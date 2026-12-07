package cartas;

import modelo.Jogador;
import motor.ContextoJogo;

public class CartaAtaqueRetroativo extends CartaBase {
    public CartaAtaqueRetroativo(String cor) {
        super(cor, "T");
    }

    @Override
    public String getDescricao() {
        return "Ataque Retroativo: jogador anterior compra 1 carta";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        Jogador alvo = contexto.getJogadorAnterior();// <1
        System.out.println("-> EFEITO: " + alvo.getNome() + " (jogador anterior) comprou 1 carta!");
        contexto.comprarCartasPara(alvo, 1);
    }
}