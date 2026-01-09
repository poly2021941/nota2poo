import java.util.ArrayList;
import java.util.List;

public class Banco {
   private  List<Cliente> Clientes;
   private List<Conta> Contas;

    //constructor vazio- é um método especial que não aceita
    // parâmetros e é usado para criar uma instância da classe, garantindo
    // que os atributos, como listas, tenham um estado inicial definido, mesmo que vazio.
    public Banco(){
        this.Clientes = new ArrayList<>();
        this.Contas = new ArrayList<>();
    }


    //procurar cliente cadastrado
    public Cliente buscarCliente(String cpf) {
        for (int i = 0; i < Clientes.size(); i++) {
            Cliente c = Clientes.get(i);
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }
    //buscar conta
    public Conta buscarConta(int numero, int agencia){
        for(int i = 0; i < Contas.size(); i++){
          Conta c = Contas.get(i);

          if(c.getNumero() == numero && c.getAgencia() == agencia){
              return c;
          }
        }
        return null;
    }


}
