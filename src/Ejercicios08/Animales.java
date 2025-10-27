package Ejercicios08;

import java.util.Set;

public class HashSet {

    public static void main(String[] args) {
        Set<String> animales= new HashSet<>();

        animales.add("pato");
        animales.add("gato");
        animales.add("vaca");
        System.out.println("contenido del set :" + animales);
    }
}
