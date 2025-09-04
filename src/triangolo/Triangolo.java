package triangolo;

import poligono.Poligono;

public class Triangolo implements Poligono {
    private double cateto1;
    private double cateto2;
    private double ipotenusa;

    public Triangolo(double cateto1, double cateto2, double ipotenusa) {
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
        this.ipotenusa = ipotenusa;
    }


    @Override
    public double calcolaArea() {
        return (cateto1 * cateto2) / 2;
    }

    @Override
    public double calcolaPerimetro() {
        return cateto1 + cateto2 + ipotenusa;
    }


    // Altro metodo extra
    public void stampaLati() {
        System.out.println("Lati: " + cateto1 + ", " + cateto2 + ", " + ipotenusa);
    }
}
