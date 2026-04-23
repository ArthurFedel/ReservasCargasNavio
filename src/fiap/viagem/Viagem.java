package fiap.viagem;

import br.fiap.carga.Carga;

public class Viagem {
    private double capacidade;
    private int index;
    private Carga[] carga;

    public Viagem() {
        this.capacidade = 10000;
        this.index = 0;
        this.carga = new Carga[20];
    }

    public boolean reservar(Carga carga){
       if (permitidoReservar(carga.getPeso())){
           this.carga[index] = carga;
           index++;
           return true;
       }
       return false;
    }

    public boolean permitidoReservar(double peso){
        double aux = capacidadeReservada();
        if (index < carga.length && aux + peso <= capacidade){
            return true;
        }
        return false;
    }

    public double capacidadeReservada(){
        double total = 0;
        for (int i = 0; i < index; i++) {
            total += carga[i].getPeso();
        }
        return total;
    }

    public String getDados(){
        String aux = "";
        for (int i = 0; i < index; i++) {
            aux += carga[i].getDados();
        }
        return aux;
    }
}
