package batalhanaval;

/****************************
 Tabuleiro.java
 Descriçao: Classe que representa o tabuleiro do jogo.
 @author Vivian Petrille
 @author Maria Luiza Dias
 @author Luiz Gabriel
 ****************************/
public class Tabuleiro {
    private int nLinhas;
    private int nColunas;
    private Compartimento[][] matriz;
    private boolean[][] jogadas;

    public Tabuleiro(int nLinhas, int nColunas) {
        this.nLinhas = nLinhas;
        this.nColunas = nColunas;
        this.matriz = new Compartimento[nLinhas][nColunas];
        this.jogadas = new boolean[nLinhas][nColunas];
    }
    //Determina j colunas para i linhas.
    public void inicializa() {
        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {
                matriz[i][j] = null;
            }
        }
    }

    public Compartimento[][] getMatriz() {
        return this.matriz;
    }

    public boolean jaFoiJogada(int linha, int coluna) {
        return jogadas[linha][coluna];
    }

    public Compartimento atira(int linha, int coluna) {
        jogadas[linha][coluna] = true;
        return matriz[linha][coluna];  // null = água, senão = acerto
    }
}