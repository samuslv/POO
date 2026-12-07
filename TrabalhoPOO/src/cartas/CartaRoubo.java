package cartas;

import java.util.Random;
import modelo.Jogador;
import motor.ContextoJogo;

public class CartaRoubo extends CartaBase {
    public CartaRoubo(String cor) {
        super(cor, "X");
    }

    @Override
    public String getDescricao() {
        return "Customizada X (Roubo): rouba 1 carta aleatória do próximo jogador";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        Jogador atual = contexto.getJogadorAtual();
        Jogador vitima = contexto.getProximoJogador();

        if (!vitima.semCartas()) {
            int idx = new Random().nextInt(vitima.getMao().size());
            Carta roubada = vitima.removerCarta(idx);
            atual.receberCarta(roubada);
            System.out.println("-> EFEITO X: " + atual.getNome() + " roubou 1 carta de " + vitima.getNome() + "!");
        }
    }
}