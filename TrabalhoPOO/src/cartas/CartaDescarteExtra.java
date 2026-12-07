package cartas;

import java.util.Random;
import modelo.Jogador;
import motor.ContextoJogo;

public class CartaDescarteExtra extends CartaBase {
    public CartaDescarteExtra(String cor) {
        super(cor, "Y");
    }

    @Override
    public String getDescricao() {
        return "Customizada Y (Fúria): descarta 1 carta aleatória extra da própria mão";
    }

    @Override
    public void executarEfeito(ContextoJogo contexto) {
        Jogador atual = contexto.getJogadorAtual();

        if (!atual.semCartas()) {
            int idx = new Random().nextInt(atual.getMao().size());
            Carta extra = atual.removerCarta(idx);
            contexto.adicionarAoMonteMorto(extra);
            System.out.println("-> EFEITO Y: " + atual.getNome() + " descartou automaticamente a carta " + extra + "!");
        }
    }
}