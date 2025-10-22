import Model.Bispo;
import Model.Cavalo;
import Model.Peao;

public class Main {
    public static void main(String[] args) {

        Peao peao = new Peao();
        Cavalo cavalo = new Cavalo();
        Bispo bispo = new Bispo();

        peao.mover();
        cavalo.mover();
        bispo.mover();
    }
}