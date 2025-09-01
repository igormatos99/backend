import java.util.ArrayList;

public class BasePorto {
    private String nome;
    ArrayList<Barco> barcosAtracados = new ArrayList<Barco>();


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Barco> getBarcosAtracados() {
        return barcosAtracados;
    }

    public void setBarcosAtracados(ArrayList<Barco> barcosAtracados) {
        this.barcosAtracados = barcosAtracados;
    }

    public void atracarBarco(Barco barco) {
        barcosAtracados.add(barco);
    }

    public void desatracarBarco(Barco barco) {
        barcosAtracados.remove(barco);
    }
}
