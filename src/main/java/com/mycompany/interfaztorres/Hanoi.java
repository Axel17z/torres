package com.mycompany.interfaztorres;

import java.util.ArrayList;
import java.util.List;

public class Hanoi {
    private List<String> pasos = new ArrayList<>();

    public void resolver(int n, char origen, char aux, char destino) {
        pasos.clear();
        resolverRec(n, origen, aux, destino);
    }

    private void resolverRec(int n, char origen, char aux, char destino) {
        if (n == 1) {
            pasos.add("Mover disco 1 de " + origen + " a " + destino);
        } else {
            resolverRec(n - 1, origen, destino, aux);
            pasos.add("Mover disco " + n + " de " + origen + " a " + destino);
            resolverRec(n - 1, aux, origen, destino);
        }
    }

    public List<String> getPasos() {
        return pasos;
    }
}
