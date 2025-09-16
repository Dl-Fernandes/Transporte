package Transporte;

import java.util.Scanner;

public class Transporte {
    protected int capacidadeTanque, numeroPassageiros;
    protected double preco;
    
    public Transporte(){
        this.capacidadeTanque = 0;
        this.numeroPassageiros = 0;
        this.preco = 0.0;
    }

    public Transporte(int capacidadeTanque, int numeroPassageiros, double preco) {
        this.capacidadeTanque = capacidadeTanque;
        this.numeroPassageiros = numeroPassageiros;
        this.preco = preco;
    }

    public int getCapacidadeTanque() {
        return capacidadeTanque;
    }

    public void setCapacidadeTanque(int capacidadeTanque) {
        this.capacidadeTanque = capacidadeTanque;
    }

    public int getNumeroPassageiros() {
        return numeroPassageiros;
    }

    public void setNumeroPassageiros(int numeroPassageiros) {
        this.numeroPassageiros = numeroPassageiros;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void entrada(){
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        while(!valido){

             try{
                System.out.print("Digite a capacidade do tanque: ");
                setCapacidadeTanque(Integer.parseInt(sc.nextLine()));
                System.out.print("Digite o número de passageiros: " );
                setNumeroPassageiros(Integer.parseInt(sc.nextLine()));
                System.out.print("Digite o preço: ");
                setPreco(Double.parseDouble(sc.nextLine()));

            valido = true;
        } catch(NumberFormatException e){
            System.out.println("Entrada inválida. Tente novamente.");
            }
        }
    }

    public void imprimir(){
        System.out.println("Capacidade do tanque: " + capacidadeTanque);
        System.out.println("Número de passageiros: " + numeroPassageiros);
        System.out.println("Preço: " + preco);
    }
    
}
