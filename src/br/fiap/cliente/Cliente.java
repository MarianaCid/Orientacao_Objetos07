package br.fiap.cliente;

public class Cliente {
    private int cnpj;
    private String cliente;


    public Cliente(int cnpj, String cliente) {
        this.cnpj = cnpj;
        this.cliente = cliente;
    }

    //get -> pega um valor e retorna um valor
    public String getCliente(){
        return cliente;
    }

    // set -> alterar
    public void setCliente(String cliente){
        this.cliente = cliente;
    }

    public int getCnpj(){
        return cnpj;
    }

    public String getDados(){
        String aux = "";

        aux += "CNPJ: " + cnpj + "\n";
        aux += "Cliente: " + cliente + "\n";

        return aux;
    }
}
