package dobackaofront;

import dobackaofront.controller.BancoDeDados;
import dobackaofront.model.Item;
import dobackaofront.model.Venda;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        BancoDeDados banco = new BancoDeDados();

        ArrayList<Item> itens = banco.getItens();

        Venda v = new Venda();

        v.adicionarItem(2, itens);
        v.adicionarItem(1, itens);
        v.adicionarItem(1, itens);

        v.calcularTotal();

//        Item paoCarioca = new Item(1, "Pão Carioquinha", 10);
//        Item paoDeCoco = new Item(2, "Pão Doce de Coco", 5.20);
//        Item paoGoiabinha = new Item(3, "Pão Doce c/ Goiabinha", 6.30);
//        Item paoSovado = new Item(4, "Pão Sovado", 4.20);
//        Item paoMassaFina = new Item(5, "Pão Massa Fina", 4.10);
//
//        Venda v = new Venda();
//
//        v.adicionarItem(paoCarioca);
//        v.adicionarItem(paoGoiabinha);
//        v.adicionarItem(paoSovado);
//        v.adicionarItem(paoDeCoco);
//
//        v.removerItem(1);
//
//        v.calcularTotal();
    }
}
