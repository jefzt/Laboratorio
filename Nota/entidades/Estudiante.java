package entidades;

public class Estudiante {
    private String nombre;
    private String materia;
    private double n1, n2, n3, promedio;

    public Estudiante() {}

    public Estudiante(String nombre, String materia, double n1, double n2, double n3, double promedio) {
        this.nombre = nombre;
        this.materia = materia;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.promedio = promedio;
    }

    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) { 
        this.nombre = nombre; }
    public String getMateria() { 
        return materia; }
    public void setMateria(String materia) { 
        this.materia = materia; }
    public double getN1() { 
        return n1; }
    public void setN1(double n1) { 
        this.n1 = n1; }
    public double getN2() { 
        return n2; }
    public void setN2(double n2) { 
        this.n2 = n2; }
    public double getN3() { 
        return n3; }
    public void setN3(double n3) { 
        this.n3 = n3; }
    public double getPromedio() { 
        return promedio; }
    public void setPromedio(double promedio) { 
        this.promedio = promedio; }
}