package Transporte;

public class AppTransporte {
    public static void main(String[] args) {
        Transporte[] frota = new Transporte[20];

        for(int i = 0; i < 10; i++){
            System.out.println("\nCadastro do Avião " + (i+1) + ":");
            Aviao aviao = new Aviao();
            aviao.entrada();
            frota[i] = aviao;
        }

        for(int i = 10; i < 20; i++){
            System.out.println("\nCadastro do Navio " + (i-9) + ":");
            Navio navio = new Navio();
            navio.entrada();
            frota[i] = navio;
        }

        System.out.println("\n====Frota Cadastrada====");
        for (Transporte t: frota){
            t.imprimir();
            System.out.println("------------------------------------------");
        }
    }
}
