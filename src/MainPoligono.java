
import quadrato.Quadrato;
import triangolo.Triangolo;

public class MainPoligono {
    public static void main(String[] args) throws Exception {
        

        Triangolo t = new Triangolo(5, 6, 8);
        System.out.println("L'area del triangolo è: " + t.calcolaArea() + "\nIl perimetro del triangolo è: " + t.calcolaPerimetro());

        Quadrato q = new Quadrato(9);
        System.out.println("L'area del quadrato è: " + q.calcolaArea() + "\nIl perimetro del quadrato è: " + q.calcolaPerimetro());


        // Utilizziamo i metodi extra creati
        t.stampaLati();
        q.stampaLato();


    }
}
