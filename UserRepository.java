import java.util.ArrayList;
import java.util.List;

public class UserRepository{
    private List<Pedido> listarTudo = new ArrayList<>();

    public void salvar (Pedido pedido){
        listarTudo.add(pedido);
    }

    public List<Pedido> listarTudo(){
        return listarTudo;
    }
}