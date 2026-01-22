package dobackaofront.model;

import java.util.ArrayList;

public class Venda {

    ArrayList<Item> paes;

    public Venda() {
        this.paes = new ArrayList<>();
    }

    public void adicionarItem(Item item) {
        paes.add(item);
    }

    public void adicionarItem(int codigo, ArrayList<Item> itens) {
        for (Item item : itens) {
            if (item.getCodigo() == codigo) {
                paes.add(item);
                return;
            }
        }
        System.out.println("Item com código " + codigo + " não encontrado!");
    }

    public void removerItem(int codigo) {
        String itemRemovido = "";

        for (int i = 0; i < paes.size(); i++) {
            if (paes.get(i).getCodigo() == codigo) {
                itemRemovido = paes.get(i).getNome();

                paes.remove(i);
                i = paes.size();
            }
        }
        System.out.printf("Item %s com sucesso!", itemRemovido);
    }

    public void calcularTotal() {
        double valorTotal = 0;

        for (int i = 0; i < paes.size(); i++) {
            valorTotal += paes.get(i).getPreco();
        }

        System.out.printf("O total da compra é: R$ %.2f", valorTotal);
    }
}
