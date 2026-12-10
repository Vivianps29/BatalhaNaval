package batalhanaval;

/****************************
 NavioTanque.java
 Descriçao: Classe que representa um navio do tipo navio-tanque.
 @author Vivian Petrille
 @author Maria Luiza Dias
 @author Luiz Gabriel
 ******************************/
public class NavioTanque extends Navio {
    public NavioTanque(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public NavioTanque() {
        super();
    }

    public NavioTanque(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}