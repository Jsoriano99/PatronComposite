import java.util.ArrayList;
import java.util.List;

public class Espacio implements Componente{
    //lista donde añadiremos los elementos
    private List<Componente> lista = new ArrayList<>();
    private String nombre;

    public Espacio(String nombre){
        this.nombre = nombre;
    }

    //metodo para asignar elementos en la lista
    public void aniadir(Componente a){
        lista.add(a);
    }

    //metodo de calcularGasto()
    public double calcularGasto(){
        double total = 0.0;
        for(Componente c : lista){
            total += c.calcularGasto();
        }
        return total;
    }
}
