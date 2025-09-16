package Transporte;

import java.util.Scanner;

public class Aviao extends Transporte {
    private String prefixo, dataRevisao;

    public Aviao(){
        super();
        this.prefixo = "";
        this.dataRevisao = "";
    }

    public Aviao(String prefixo, String dataRevisao) {
        this.prefixo = prefixo;
        this.dataRevisao = dataRevisao;
    }

    public Aviao(int capacidadeTanque, int numeroPassageiros, double preco, String prefixo, String dataRevisao) {
        super(capacidadeTanque, numeroPassageiros, preco);
        this.prefixo = prefixo;
        this.dataRevisao = dataRevisao;
    }

    public String getPrefixo() {
        return prefixo;
    }

    public void setPrefixo(String prefixo) {
        this.prefixo = prefixo;
    }

    public String getDataRevisao() {
        return dataRevisao;
    }

    public void setDataRevisao(String dataRevisao) {
        this.dataRevisao = dataRevisao;
    }

    public void entrada(){
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        while(!valido){
            try{
                super.entrada();
                System.out.print("Digite o prefixo do avião: ");
                setPrefixo(sc.nextLine());
                System.out.print("Digite a data de revisão: ");
                setDataRevisao(sc.nextLine());

                valido = true;
         } catch(Exception e){
            System.out.println("Erro: tipo de dado inválido. Tente novamente.");
            sc.nextLine();
            }
        }
    }

    public void reajustarPreco(double percentual){
        preco += preco * (percentual/100);
    }

    public void imprimir(){
        System.out.println("----Dados do Avião----");
       System.out.println("Prefixo: " + prefixo);
        super.imprimir();
        System.out.println("Data da revisão: " + dataRevisao);
    }
}

