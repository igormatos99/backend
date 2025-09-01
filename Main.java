import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Barco> barcos = new ArrayList<Barco>();
        barcos.add(new Barco("Barco1", 15));
        barcos.add(new Barco("Barco2", 5));
        barcos.add(new Barco("Barco3", 11));
        barcos.add(new Barco("Barco4", 15));
        barcos.add(new Barco("Barco5", 7));

        PortoPequeno pequeno = new PortoPequeno();
        PortoGrande grande = new PortoGrande();

        for (Barco barco : barcos) {
            if (barco.getTamanho() < 10) {
                pequeno.atracarBarco(barco);
            } else {
                grande.atracarBarco(barco);
            }
        }
        for (Barco barco : barcos) {
            System.out.println(barco.getNome()+" atracado no porto " );
        }
    }

}
