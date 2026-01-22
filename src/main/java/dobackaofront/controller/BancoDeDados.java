package dobackaofront.controller;

import dobackaofront.model.Item;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class BancoDeDados {

    ArrayList<String> linhas;
    ArrayList<Item> itens;

    public BancoDeDados() {
        this.linhas = new ArrayList<>();

        lerDados();

        itens = new ArrayList<>();
        transformarLinhasEmObjetos(linhas);
    }

    public void lerDados() {
        try {
            InputStream is = getClass().getClassLoader().getResourceAsStream("produtos.txt");

            if (is == null) {
                throw new RuntimeException("Arquivo produtos.txt não encontrado dentro de src/main/resources!");
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String linha = br.readLine();
            while (linha != null) {
                linhas.add(linha);

                System.out.println(linha);
                linha = br.readLine();
            }

            System.out.println("Arquivo de texto lido com sucesso!");

        } catch (Exception e) {
            System.out.println("Arquivo de cadastro de produtos não foi encontrado!");
            System.err.println(e);
        }
    }

    public void transformarLinhasEmObjetos(ArrayList<String> linhas) {
        String[] itensTexto = new String[3];

        Item item;
        int codigo;
        String nome;
        double preco;


        for (int i = 0; i < linhas.size(); i++) {
            itensTexto = linhas.get(i).split(",");

            codigo = Integer.parseInt(itensTexto[0]);
            nome = itensTexto[1];
            preco = Double.parseDouble(itensTexto[2]);

            item = new Item(codigo, nome, preco);

            itens.add(item);
        }
    }

    public ArrayList<Item> getItens() {
        return itens;
    }
}
