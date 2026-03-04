package clases;

import java.util.HashMap;
import entidades.Estudiante;

public class ModeloDatos {
    private HashMap<String, Estudiante> estudiantesMap;

    public ModeloDatos() {
        estudiantesMap = new HashMap<>();
    }

    public String registrarEstudiante(Estudiante e) {
        if(!estudiantesMap.containsKey(e.getNombre())) {
            estudiantesMap.put(e.getNombre(), e);
            return "ok";
        }
        return "Estudiante existente";
    }

    public Estudiante consultaEstudiante(String nombre) {
        return estudiantesMap.get(nombre);
    }

    public String imprimirLista() {
        StringBuilder sb = new StringBuilder("DATOS ESTUDIANTES");
        for(Estudiante e : estudiantesMap.values()) {
            sb.append("Nombre: ").append(e.getNombre())
              .append(", Materia: ").append(e.getMateria())
              .append(", Nota1: ").append(e.getN1())
              .append(", Nota2: ").append(e.getN2())
              .append(", Nota3: ").append(e.getN3())
              .append(", Promedio: ").append(e.getPromedio())
              
        }
        return sb.toString();
    }

    public void eliminarEstudiante(String nombre) {
        estudiantesMap.remove(nombre);
    }
}