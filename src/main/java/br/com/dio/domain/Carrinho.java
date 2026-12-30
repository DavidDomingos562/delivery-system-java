package br.com.dio.domain;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrinho {
    private List<ItemPedido> comidas = new ArrayList<>();

    public void adicionarComida(Comida comida, int quantidade) {
        if (comida == null || quantidade <= 0) {
            System.out.println("Algo deu Errado");
            return;
        }
        ItemPedido item = ItemPedido.builder().comida(comida).quantidade(quantidade).build();
        comidas.add(item);
        System.out.println(quantidade + " " + comida.getNome() + " Adicionado Ao carrinho");

    }

    public void removerComida(Comida comida) {
        if (comida == null || !comidas.removeIf(c -> c.getComida().equals(comida))) {
            System.out.println("Comida não encontrdada no carrinho");
            return;
        }
        System.out.println("Comida removida no carrinho");

    }

    public void limparCarrinho(){
        comidas.clear();
    }

    public void removerUmaUnidade(Comida comida) {
        Iterator<ItemPedido> it = comidas.iterator();

        while (it.hasNext()) {
            ItemPedido item = it.next();
            if (item.getComida().equals(comida)) {
                if(item.getQuantidade() > 1) {
                    item.diminuirUmaUnidade();
                }else{
                    it.remove();
                }
                return;
            }
        }
    }

    public BigDecimal calcularTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedido item : comidas) {
            total = total.add(item.calcularCarrinho());
        }
        System.out.printf("Total do carrinho: %.2f%n", total);
        return total;
    }

    public void mostrarCarrinho() {
        System.out.println("CARRINHO \uD83D\uDED2");
        for (ItemPedido item : comidas) {
            System.out.println(item.getComida() + " x" + item.getQuantidade());
        }
    }

    public List<ItemPedido> getComidas() {
        return List.copyOf(comidas);
    }
}
