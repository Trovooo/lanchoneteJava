public class Pedido {
    public int id;
    public String nomeCliente;
    public String lanche;

    

    public Pedido (int id, String nomeCliente, String lanche){
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.lanche = lanche;
    }

    public int getId(){
        return id;
    }

    public String getNomeCliente (){
        return nomeCliente;
    }

 
    public String getLanche (){
        return lanche;
    }
}