package br.fiap.util;


import br.fiap.carga.Carga;
import br.fiap.cliente.Cliente;
import br.fiap.viagem.Viagem;

import java.text.DecimalFormat;

import static javax.swing.JOptionPane.*;
import static java.lang.Integer.parseInt;

public class Util {
    static DecimalFormat fMoeda = new DecimalFormat("#,##0.00");

    private Viagem viagem = new Viagem();

    public void menu(){
        int opcao;
        String aux = "Reserva de Cargas Boa Viagem\n";
        aux += "[1] Reservar Carga \n";
        aux += "[2] Pesquisar \n";
        aux += "[3] Exibir Reserva \n";
        aux += "[4] Capacidade Reservada \n";
        aux += "[5] Cancelar \n";
        aux += "[6] Finalizar \n";

        do{
            opcao = parseInt(showInputDialog(aux));
            switch (opcao){
                case 1 -> reservarCarga();
                case 2 -> pesquisar();
                case 3 -> exibirCarga();
                case 4 -> capacidadeReservada();
                case 5 -> cancelar();
                case 6 -> showMessageDialog(null, "Até Breve");
                default -> showMessageDialog(null, "Opção Inválida");
            }
        }while (opcao!=6);
    }


    private void reservarCarga() {
        int cnpj;
        String destino, nomeCliente;

        cnpj = parseInt(showInputDialog("CNPJ"));
        destino = showInputDialog("Destino");
        nomeCliente = showInputDialog("Nome do Cliente");

        Cliente cliente = new Cliente(cnpj, nomeCliente);
        Carga carga = new Carga(destino, cliente);

        if (viagem.reservar(carga)) {
            showMessageDialog(null, "Carga reservada com sucesso");
        } else {
            showMessageDialog(null, "Erro, entre em contato no 0800");
        }
    }

    private void pesquisar() {
        int id = parseInt(showInputDialog("ID para busca: "));
        Carga carga = viagem.pesquisar(id);
        if (carga == null){
            showMessageDialog(null,"Carga não encontrada!");
        }else {
            showMessageDialog(null,carga.getDados());
        }

    }

    private void exibirCarga() {
        showMessageDialog(null, viagem.getDados());
    }

    private void capacidadeReservada() {
        double total = viagem.capacidadeReservada();
        showMessageDialog(null,"Capacidade Reservada ---> " + fMoeda.format(total));
    }

    private void cancelar(){
        int id = parseInt(showInputDialog("ID para busca: "));
        if (viagem.cancelar(id)){
            showMessageDialog(null,"Carga cancelada com sucesso!");
        } else {
            showMessageDialog(null, "Erro ao cancelar a carga");
        }
    }
}
