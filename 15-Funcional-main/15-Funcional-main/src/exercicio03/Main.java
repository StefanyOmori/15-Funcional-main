package exercicio03;

import exercicio02.Empregado;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        List<Produto> lista = new ArrayList<>();
        lista.add(new Produto("D",1100.0,"Eletrônicos"));
        lista.add(new Produto("A",10.0,"Comida"));

        /*Predicate<Produto> filtroPreco =
                e -> (e.getPreco() >= 5000 && e.getPreco() <= 15000);

        lista.stream()
                .filter(filtroPreco)
                .forEach();*/

        /*lista.stream()
                .map(e -> new Empregado(e.nome(),e.anosExperiencia(),e.salario() * (filtro.test(e) ? 1.2 : 1.1)))
                .sorted(Comparator.comparing(Empregado::nome))
                .forEach(System.out::println);*/

        /*
    a) Selecione apenas os produtos da categoria "Eletrônicos" cujo preço seja maior que
1000.0 (usando filter).
    b) Transforme esses produtos em uma lista de Strings no formato:
            "NOME_EM_MAIÚSCULO - Preço com desconto: X“ (aplicando 10% de desconto no
    preço com map).
    c) Exiba a nova lista resultante.*/

    }
}
