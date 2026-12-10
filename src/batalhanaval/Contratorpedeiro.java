package batalhanaval;

/****************************
 Contratorpedeiro.java
 Descriçao: Classe que representa um navio do tipo Contratorpedeiro.
 @author Vivian Petrille
 @author Maria Luiza Dias
 @author Luiz Gabriel
 ******************************/
public class Contratorpedeiro extends Navio {
    public Contratorpedeiro(String nome, int tamanho) {
        super(nome, tamanho);
    }

    public Contratorpedeiro() {
        super();
    }

    public Contratorpedeiro(int tamanho, char simbolo) {
        super(tamanho, simbolo);
    }
}