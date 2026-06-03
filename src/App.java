
import java.util.Arrays;
import java.util.concurrent.Callable;

import controllers.SortPersonaMethods;
import models.*;
import utils.*;
public class App {
    public static Persona[] generarPersonas(int cantidad){
        Persona[] personas = new Persona[cantidad];
        for (int i = 0; i < cantidad; i++) {
            String nombre = "Persona" + (i+1);
            int edad = (int) (Math.random()*101);
            personas[i] = new Persona(nombre,edad); 
        }       
        return personas;
    }
    public static void imprimir(Resultado r){
        System.out.println(r.getEscenario() + "/" + r.getAlgoritmo()+ "/" + r.getSample()+ "/" + r.getTiempoMillis()+"ms");
    }
    public static void ejecutarEscenarioDesordenado(int size, SortPersonaMethods controller){
        Persona[] base = generarPersonas(size);
        Persona[] copiaInsercion = base.clone();
        Persona[] copiaQuick = base.clone();
        Callable<Void> insertion = () -> {
            controller.insertionSort(copiaInsercion);
            return null;
        };
        Callable<Void> quick = () -> {
            controller.quickSort(copiaQuick, 0, copiaQuick.length -1);
            return null;
        };
        Resultado r1 = Benchmarking.medirTiempo(insertion, "Insercion","Desordenado", size);
        Resultado r2 = Benchmarking.medirTiempo(quick, "QuickSort","Desordenado", size);
        imprimir(r1);
        imprimir(r2);
    }

    public static void ejecutarEscenarioCasiOrdenado(int size, SortPersonaMethods controller){
        Persona[] base = generarPersonas(size);
        controller.insertionSort(base);

        Persona[] baseMasUno = Arrays.copyOf(base,base.length +1);
        baseMasUno[baseMasUno.length -1] = new Persona("Persona Nueva", (int) (Math.random()*101));
        Persona[] copiaInsercion = baseMasUno.clone();
        Persona[] copiaQuick = baseMasUno.clone();
        Callable<Void> insertion = () -> {
            controller.insertionSort(copiaInsercion);
            return null;
        };
        Callable<Void> quick = () -> {
            controller.quickSort(copiaQuick, 0, copiaQuick.length -1);
            return null;
        };
        Resultado r1 = Benchmarking.medirTiempo(insertion, "Insercion", "Casi Ordenado + 1 persona", size +1);
        imprimir(r1);
        Resultado r2 = Benchmarking.medirTiempo(quick, "QuickSort", "Casi Ordenado + 1 persona", size +1);
        imprimir(r2);
    }
    public static void main(String[] args) throws Exception {
        int[] tamanios = {10000, 50000, 100000};
        SortPersonaMethods controller = new SortPersonaMethods();

        for (int tam : tamanios) {
            ejecutarEscenarioDesordenado(tam, controller);
            ejecutarEscenarioCasiOrdenado(tam, controller);
            System.out.println();
        }

    }

}
