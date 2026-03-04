package clases;

import entidades.Estudiante;

public class Procesos {
    public double calcularPromedio(Estudiante e) {
        if(validar(e)) {
            double prom = (e.getN1() + e.getN2() + e.getN3()) / 3;
            e.setPromedio(prom);
            return prom;
        }
        return -1;
    }

    public boolean validar(Estudiante e) {
        return (e.getN1() >=0 && e.getN1() <=5 &&
                e.getN2() >=0 && e.getN2() <=5 &&
                e.getN3() >=0 && e.getN3() <=5);
    }

    public String estado(double promedio) {
        return promedio >= 3.0 ? "GANA" : "PIERDE";
    }
}