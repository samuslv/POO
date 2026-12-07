package motor;

import cartas.Carta;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import modelo.Jogador;

public class MotorJogo {
    private ContextoJogo contexto;
    private Scanner scanner;

    public MotorJogo(List<Jogador> jogadores, List<Carta> baralho) { // guarda lista de jogadores e do baralho
        this.contexto = new ContextoJogo(jogadores, baralho);// <2
        this.scanner = new Scanner(System.in); // durante os turnos
    }

    public void iniciar() { // PPP
        distribuirCartasIniciais(); //<1
        prepararMonteMortoInicial(); //<1
        sortearJogadorInicial(); //<1

        Jogador vencedor = null;

        while (vencedor == null) { //PARTid
            Jogador atual = contexto.getJogadorAtual(); // <1
            executarTurno(atual); // <1 AAA

            if (atual.semCartas()) { // VOLTA
                vencedor = atual;
            } else {
                contexto.avancarTurno();//<1
            }
        }

        System.out.println("\n==========================================");
        System.out.println("FIM DE JOGO! O vencedor é: " + vencedor.getNome() + "!");
        System.out.println("==========================================");
    }

    private void distribuirCartasIniciais() {
        for (int rodada = 0; rodada < 7; rodada++) { //7 cartas
            for (Jogador jogador : contexto.getJogadores()) { //N de pessoas
                jogador.receberCarta(contexto.comprarCartaDoDeque()); //<2 . (.)
            }
        }
    }

    private void prepararMonteMortoInicial() {
        Carta primeiraCarta = contexto.comprarCartaDoDeque(); //<2
        contexto.adicionarAoMonteMorto(primeiraCarta); //<2 GUARDA
    }

    private void sortearJogadorInicial() {
        int sorteado = new Random().nextInt(contexto.getJogadores().size()); // baseado no tam ele vai randomizar
        contexto.setIndiceJogadorAtual(sorteado); //<2
        System.out.println("------------------------------------------");
        System.out.println("\nJogador sorteado para começar: " + contexto.getJogadorAtual().getNome()); // < quem vai agora baseado no get
    }

    private void executarTurno(Jogador jogador) {// >1 AAA V
        boolean turnoConcluido = false;

        while (!turnoConcluido) {
            Carta topo = contexto.getCartaTopoMonteMorto(); // só lê o que ele deixou lá

            System.out.println("\n------------------------------------------");
            System.out.println("Vez de: " + jogador.getNome()); // V
            System.out.println("\nCarta no topo do monte: " + topo); // só 
            System.out.println("\nSuas cartas:");

            List<Carta> mao = jogador.getMao(); // V
            for (int i = 0; i < mao.size(); i++) {
                System.out.println("  [" + i + "] " + mao.get(i)); // .TS
            }

            System.out.println("\nEscolha uma ação:");
            System.out.println("  1 - Descartar uma carta");
            System.out.println("  2 - Comprar uma carta e passar a vez");
            System.out.println("------------------------------------------");
            System.out.print("Opção: ");

            int opcao = lerInteiro();//<1

            if (opcao == 2) {
                Carta comprada = contexto.comprarCartaDoDeque(); //ja falo
                jogador.receberCarta(comprada); //ja falo
                System.out.println("------------------------------------------");
                System.out.println(jogador.getNome() + " comprou: " + comprada + " e passou a vez.");
                turnoConcluido = true;

            } else if (opcao == 1) {
                System.out.println("------------------------------------------");
                System.out.print("Digite o número (índice) da carta que deseja jogar: ");
                int indiceCarta = lerInteiro(); //ja falo

                if (indiceCarta < 0 || indiceCarta >= mao.size()) { //ta acerto?
                    System.out.println("------------------------------------------");
                    System.out.println("Índice inválido! Tente novamente.");
                    continue; //lta
                }

                Carta escolhida = mao.get(indiceCarta); //escolhe pra joga (BBB)

                if (escolhida.podeSerJogadaSobre(topo)) { //ve se pode com a do topo (já falo)
                    jogador.removerCarta(indiceCarta); //jogador tira
                    contexto.adicionarAoMonteMorto(escolhida); //carta vai pro jogo (morto)
                    System.out.println("------------------------------------------");
                    System.out.println(jogador.getNome() + " jogou: " + escolhida); //visual
                    escolhida.executarEfeito(contexto); //< MOSTRA (BBB) POLIMORFISMO
                    turnoConcluido = true; // sai while (VOLTA)
                } else { // aq vai pro while
                    System.out.println("------------------------------------------");
                    System.out.println("Jogada inválida! A carta precisa ter a mesma COR ou SÍMBOLO do topo.");
                }
            } else {
                System.out.println("------------------------------------------");
                System.out.println("Opção inválida! Digite 1 ou 2.");
            }
        }
    }

    private int lerInteiro() {//>1
        while (!scanner.hasNextInt()) { //ve
            System.out.println("------------------------------------------");
            scanner.next(); //reset
            System.out.print("Digite um número válido: "); 
        }
        return scanner.nextInt(); //sai com algo
    }
}   