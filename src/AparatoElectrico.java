

//lo que llamamos Elemento = "Aparato Electrico"
public class AparatoElectrico implements Componente{
    //declaramos variables
    private double consumoxHora, horasUso;

    //constructor de la clase AparatoElectrico
    public AparatoElectrico(double consumoxHora,double horasUso){
        this.consumoxHora = consumoxHora;
        this.horasUso = horasUso;
    }

    @Override
    public double calcularGasto(){
        return consumoxHora * horasUso;
    }
}
