

public class Cliente {
    //Attributes
    private String nome;
    private String email;
    private String cpf;
    private String telefone;

    //constructor
    Cliente(String nome, String email, String cpf, String telefone) throws Exception {

        //verificação para cpf não ficar vazio
    if(!cpf.isEmpty()){
        this.cpf = cpf;
    } else{
        throw new Exception("O Cpf não pode ser vazio!");
    }
    //verificação para telefone não ficar vazio

        if(!telefone.isEmpty()){
        this.telefone = telefone;
    }else {
        throw new Exception("O telefone não pode ser vazio!!");
    }
        this.nome = nome;
        this.email = email;

}
    //get- são metodos que permitem acessar o valor de um atributo privado de uma classe
    //set- " " que permitem modificar o valor de um atributo privado

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    //cpf só tem get, porque o set permite modificar o valor.
    public String getCpf() {
        return cpf;
    }

}