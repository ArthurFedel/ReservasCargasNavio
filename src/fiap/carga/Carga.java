package fiap.carga;

import fiap.cliente.Cliente;

import java.util.Random;

public class Carga {
    private int id;
    private String destino;
    private double peso;
    private Cliente cliente;

    public Carga(String destino, Cliente cliente) {
        Random r = new Random();
        this.destino = destino;
        this.cliente = cliente;
        this.id = r.nextInt(1000, 9999);
        this.peso = r.nextDouble(100, 1000);
    }

    public String getDados(){
        String aux = "";
        aux = "ID: " + id + " | Destino: " + destino + " | Peso: " + String.format("%.2f", peso) +" | Cliente: " + cliente;
        return aux;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
