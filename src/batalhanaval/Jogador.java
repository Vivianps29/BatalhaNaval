package batalhanaval;

/****************************
 Jogador.java
 Descriçao: Classe que representa um jogador do jogo.
 @author Vivian Petrille
 @author Maria Luiza Dias
 @author Luiz Gabriel
 ****************************/

public class Jogador {
    //Atributos da classe
    private String nickname;
    private int score;
    private int jogadas; //Não precisa mexer no construtor, o int já começa em 0.
    private Tabuleiro tabuleiro;

    //Construtor
    public Jogador(String nickname) {
        this.nickname = nickname;
        this.score = 0;
        this.tabuleiro = new Tabuleiro(Main.NLINHAS_TABULEIRO, Main.NCOLUNAS_TABULEIRO);
        this.tabuleiro.inicializa();
    }
    //Métodos
    public String getNickname() {
        return this.nickname;
    }

    public int getScore() {
        return this.score;
    }

    public Tabuleiro getTabuleiro() {
        return this.tabuleiro;
    }

    public int getJogadas() {
        return this.jogadas;
    }

    public void registraJogada(boolean acertou) {
        this.jogadas++;
        if (acertou)
            this.score++;
    }
}