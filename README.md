# 🛣️ Algoritmo de Dijkstra com Rastreamento de Caminho

[![NPM](https://img.shields.io/npm/l/react)](https://github.com/Samyr-Dev/Dijkstra_com_Caminho/blob/main/LICENSE)

## Sobre o Projeto

Este projeto consiste em uma implementação didática e funcional do **Algoritmo de Dijkstra**, um dos algoritmos de caminho mínimo mais conhecidos na área de Estruturas de Dados e Teoria dos Grafos. O objetivo é calcular e exibir o trajeto de menor custo entre um nó de origem e todos os outros nós em um **grafo ponderado** (com pesos não negativos).

A aplicação demonstra a lógica do algoritmo e é implementada em Java, sendo executada via console ou IDE.



![Image of Dijkstra's Algorithm showing the shortest path calculation on a graph](https://github.com/Samyr-Dev/Dijkstra_com_Caminho/blob/main/assets/Dijkstra's%20Algorithm.jpg)


---

## 🎯 Funcionalidades

* **Cálculo do Caminho Mínimo:** Determina a menor distância (custo) da origem a todos os outros vértices.
* **Rastreamento do Caminho:** Além da distância, o sistema armazena e exibe o caminho exato percorrido para alcançar o destino com o menor custo, mostrando a sequência de vértices.
* **Implementação Orientada a Objetos:** Utiliza classes em Java para representar os conceitos fundamentais de **Vértice** (Node) e **Aresta** (Edge) ou suas abstrações.

---

## 🧠 Conceitos (Algoritmo de Dijkstra)

O Algoritmo de Dijkstra é um algoritmo guloso (*greedy*) que resolve o problema do caminho mais curto para um único ponto de origem em um grafo.

* **Grafo Ponderado:** Cada conexão (aresta) entre os vértices possui um **peso** (custo ou distância).
* **Pesos Não Negativos:** O algoritmo exige que todos os pesos das arestas sejam maiores ou iguais a zero para garantir a correção do resultado.

---

## 💻 Tecnologias Utilizadas

* **Linguagem:** **Java**
* **Estrutura de Dados:** Grafos (tipicamente representados por listas de adjacência ou matrizes)
* **Build & Dependências:** **Maven** (usado para gerenciamento de projeto Java)

---

## 🚀 Como Executar o Projeto

Para rodar o projeto e testar o algoritmo:

### Pré-requisitos

* **Java Development Kit (JDK) 8+** 
* **Apache Maven**
  
### Passos de Execução

1.  **Clonar o Repositório:**
    ```bash
    git clone https://github.com/Samyr-Dev/Dijkstra_com_Caminho
    ```

2.  **Abrir na IDE:**
    * Abra a pasta clonada (`Dijkstra_com_Caminho`) na sua IDE favorita (IntelliJ IDEA, Eclipse, VS Code).

3.  **Executar a Classe Principal:**
    * Localize a classe que contém o método `main()` (provavelmente em `src/org/.../Dijkstra.java` ou similar).
    * Execute o método `main()`. O algoritmo deverá inicializar o grafo e exibir os caminhos e custos no console.

---

## 🧑‍💻 Autor

**Samyr Silva Tertuliano Deusdará**

🔗 [Linkedin](https://www.linkedin.com/in/samyrtertuliano)
