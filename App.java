import java.util.Scanner;

public class App{
    public static void main (String [] args){
        Scanner entrada = new Scanner (System.in);
        UserRepository repositorio = new UserRepository();

        int opcao =-1;
        int id = 1;

        while (opcao != 0){
            System.out.println("1- X BACON");
            System.out.println("2- X SALADA");
            System.out.println("3- X TUDO");
            System.out.println("4- X CHEESE BACON");
            System.out.println("5- Listar Pedidos");
            System.out.println("0- SAIR");
            System.out.println("ESOLHA O NUMERO ABAIXO: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            if (opcao >= 1 && opcao <= 4){
                System.out.println("Qual o seu nome?");
                String nomeCliente = entrada.nextLine();
                String lanche = "";

            if(opcao == 1)
                lanche = "X BACON";
            else if (opcao == 2)
                lanche = "X SALADA";
            else if (opcao == 3)
                lanche = "X TUDO";
            else if (opcao == 4)
                lanche = "X CHEESE BACON";

            Pedido newPedido = new Pedido (id++, nomeCliente, lanche);
            repositorio.salvar(newPedido);
            System.out.println("Pedido Registrado!");
            } else if (opcao == 5){
                System.out.println("=========PEDIDOS CADASTRADOS========");
                for(Pedido p : repositorio.listarTudo()){
                    System.out.println("ID : "  + p.getId() + "  -  "  +  "NOME: " + p.getNomeCliente() + "  -  "  + "LANCHE : " + p.getLanche());
                }
                
            }
        }
        System.out.println("ATE BREVE!!!");
    }
}