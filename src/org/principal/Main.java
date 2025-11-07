package org.principal;

import org.model.DijkstracomCaminho;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Map<Integer, List<DijkstracomCaminho.Aresta>> grafo = new HashMap<>();

        grafo.put(0, Arrays.asList(new DijkstracomCaminho.Aresta(1, 4), new DijkstracomCaminho.Aresta(2, 1)));
        grafo.put(1, Arrays.asList(new DijkstracomCaminho.Aresta(3, 1)));
        grafo.put(2, Arrays.asList(new DijkstracomCaminho.Aresta(1, 2), new DijkstracomCaminho.Aresta(3,5)));
        grafo.put(3, new ArrayList<>());

        DijkstracomCaminho.dijkstra(grafo, 0);
    }
}
