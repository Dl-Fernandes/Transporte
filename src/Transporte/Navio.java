package Transporte;

import java.util.Scanner;

public class Navio extends Transporte {
    private String nome, dataLancamento;
    private int numeroTripulantes;


    public Navio(){
        super();
        this.nome = "";
        this.numeroTripulantes = 0;
        this.dataLancamento = "";
    }

    public Navio(String nome){
        super();
        this.nome = nome;
    }

    public Navio(String nome, int numeroTripulantes, String dataLancamento) {
        this.nome = nome;
        this.numeroTripulantes = numeroTripulantes;
        this.dataLancamento = dataLancamento;
    }

    public Navio(int capacidadeTanque, int numeroPassageiros, double preco, String nome, int numeroTripulantes,
            String dataLancamento) {
        super(capacidadeTanque, numeroPassageiros, preco);
        this.nome = nome;
        this.numeroTripulantes = numeroTripulantes;
        this.dataLancamento = dataLancamento;
    }

     public Navio(int capacidadeTanque, String nome) {
        super(capacidadeTanque, 0, 0.0);
        this.nome = nome;
    }
    
     public Navio(int capacidadeTanque, int numeroPassageiros, double preco, String nome) {
        super(capacidadeTanque, numeroPassageiros, preco);
        this.nome = nome;
    }

     public String getNome() {
         return nome;
     }

     public void setNome(String nome) {
         this.nome = nome;
     }

     public int getNumeroTripulantes() {
         return numeroTripulantes;
     }

     public void setNumeroTripulantes(int numeroTripulantes) {
         this.numeroTripulantes = numeroTripulantes;
     }

     public String getDataLancamento() {
         return dataLancamento;
     }

     public void setDataLancamento(String dataLancamento) {
         this.dataLancamento = dataLancamento;
     }
    
     public void entrada(){
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        while(!valido){

            try{
                super.entrada();
                System.out.print("Digite o nome do navio: ");
                setNome(sc.nextLine());
                System.out.print("Digite a data de lançamento: ");
                setDataLancamento(sc.nextLine());
                System.out.print("Digite o número de tripulantes: ");
                setNumeroTripulantes(Integer.parseInt(sc.nextLine()));

                valido = true;
            } catch(Exception e){
                System.out.println("Erro: tipo de dado inválido. Tente novamente.");
                
            }
        }
     }

     public double passageirosPorTripulantes(){
        if(numeroTripulantes == 0){
            return 0.0;
        }
        return(double) numeroPassageiros / numeroTripulantes;
     }

     public void imprimir(){
        System.out.println("----Dados do Navio----");
        System.out.println("Nome: " + nome);
        super.imprimir();
        System.out.println("Número de tripulantes: " + numeroTripulantes);
        System.out.println("Data de lançamento: " + dataLancamento);
     }
}
