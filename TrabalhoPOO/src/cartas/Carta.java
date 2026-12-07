package cartas;

import motor.ContextoJogo;

public interface Carta {
    String getCor();
    String getSimbolo();
    String getDescricao();
    boolean podeSerJogadaSobre(Carta cartaTopo);//<2
    void executarEfeito(ContextoJogo contexto);
}