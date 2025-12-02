package org.model;
import java.util.*;

public class DijkstracomCaminho {


        // Classe auxiliar para representar arestas
        public static class Aresta {
            int destino;
            int peso;

            public Aresta(int destino, int peso) {
                this.destino = destino;
                this.peso = peso;
            }
        }

        // Método principal de Dijkstra
        public static void dijkstra(Map<Integer, List<Aresta>> grafo, int origem) {
            int n = grafo.size();
            int[] distancia = new int[n];
            int[] anterior = new int[n];
            boolean[] visitado = new boolean[n];

            Arrays.fill(distancia, Integer.MAX_VALUE);
            Arrays.fill(anterior, -1);
            distancia[origem] = 0;

            PriorityQueue<int[]> fila = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
            fila.offer(new int[]{origem, 0});

            while (!fila.isEmpty()) {
                int[] atual = fila.poll();
                int u = atual[0];

                if (visitado[u]) continue;
                visitado[u] = true;

                for (Aresta aresta : grafo.getOrDefault(u, new ArrayList<>())) {
                    int v = aresta.destino;
                    int peso = aresta.peso;

                    if (!visitado[v] && distancia[u] + peso < distancia[v]) {
                        distancia[v] = distancia[u] + peso;
                        anterior[v] = u;
                        fila.offer(new int[]{v, distancia[v]});
                    }
                }
            }

            // Exibir resultados
            System.out.println("Resultado do Algoritmo de Dijkstra:");
            for (int i = 0; i < n; i++) {
                System.out.print("Vértice " + origem + " → " + i + " | Distância: " + distancia[i]);
                System.out.print(" | Caminho: ");
                exibirCaminho(anterior, i);
                System.out.println();
            }
        }

        // Método recursivo para reconstruir o caminho
        public static void exibirCaminho(int[] anterior, int destino) {
            if (destino == -1) return;
            List<Integer> caminho = new ArrayList<>();
            for (int v = destino; v != -1; v = anterior[v]) {
                caminho.add(v);
            }
            Collections.reverse(caminho);
            for (int i = 0; i < caminho.size(); i++) {
                System.out.print(caminho.get(i));
                if (i < caminho.size() - 1) System.out.print(" -> ");
            }
        }

        // Método principal de execução
        public static void main(String[] args) {
            Map<Integer, List<Aresta>> grafo = new HashMap<>();

            // Construindo o grafo
            grafo.put(0, Arrays.asList(new Aresta(3, 4), new Aresta(2, 1)));
            grafo.put(1, Arrays.asList(new Aresta(3, 1)));
            grafo.put(2, Arrays.asList(new Aresta(1, 2), new Aresta(3, 5)));
            grafo.put(3, new ArrayList<>()); // vértice sem saída

            int origem = 0;
            dijkstra(grafo, origem);
        }
    }
