package exercicio02;

import java.util.List;
import java.util.stream.IntStream;

public record Empregado(String nome, int anosExperiencia, double salario) {
    //atributos serão passados como argumentos
    //tem get, toString, mas não tem set

}
