package quadrato;

import poligono.Poligono;

public class Quadrato implements Poligono {
    private double lato;

    
    public Quadrato(double lato) {
        this.lato = lato;
    }


    @Override
    public double calcolaArea() {
        return lato * lato;
    }

    @Override
    public double calcolaPerimetro() {
        return lato * 4;
    }


    // Metodo aggiuntivo
    public void stampaLato() {
        System.out.println("Lati del quadrato: " + lato);
    }

}
