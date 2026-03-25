README - Implementação de Pilha e Fila em Java usando ArrayList
- Descrição do Programa
Este programa foi desenvolvido na linguagem "Java"com o objetivo de implementar as estruturas de dados "Pilha" e "Fila", utilizando a classe **ArrayList** da biblioteca `java.util`.
No programa, cada operação das estruturas de dados foi implementada em funções separadas, seguindo boas práticas de programação. Todas essas funções foram posteriormente chamadas dentro da função principal **main()**, responsável por executar o programa.
- Estruturas de Dados Implementadas
O programa contém duas classes principais: Classe fila e a Classe Pilha, ambas utilizam arralist para armazenar os elementos.

-Classe Fila: representa uma estrutura de dados do tipo FIFO — First In, First Out (O primeiro a entrar é o primeiro a sair).
-Funções Implementadas na Fila: enqueue(Inserir), dequeue(Remoção),front(Primeiro elemento da fila), isEmpty(Para verificar se a fila esta vazia).
_Funcionamento da função main() na Fila
Na função main(), foi criada uma fila chamada:
Fila fila1 = new Fila();
Em seguida, foram adicionados os seguintes elementos: Linguagem, Algoritmo, Método, Web, Electronica, Laboratório
Depois disso, o programa executa as seguintes operações:
System.out.println("Item removido: " + fila1.dequeue());
Remove o primeiro elemento da fila.
System.out.println("Item da frente: " + fila1.front());
Mostra o primeiro elemento atual da fila.
System.out.println("Fila vazia: " + fila1.isEmpty());
Verifica se a fila está vazia.

- Classe Pilha: representa uma estrutura de dados do tipo LIFO — Last In, First Out.(O último a entrar é o primeiro a sair.
-Funções Implementadas na Pilha: push(Inserir), pop(remover), peek(elemento do topo), isEmpty(Para verificar se a fila esta vazia).
-Funcionamento da função main() na Pilha
Na função "main()", foi criada uma pilha chamada:
Pilha pilha = new Pilha();
Em seguida, foram inseridos os seguintes valores:20,22,24,26.
Depois disso, o programa executa as seguintes operações:
System.out.println("Ver o topo: " + pilha.peek());
Mostra o elemento do topo da pilha.
System.out.println("Item removido: " + pilha.pop());
Remove o elemento do topo da pilha.
System.out.println("Pilha vazia: " + pilha.isEmpty());
Verifica se a pilha está vazia.

Uma característica importante deste programa é que:
* Cada operação foi implementada em uma função separada
* As funções foram organizadas dentro das classes
* Todas as funções foram chamadas dentro da função **main()**
* Foi utilizada a estrutura **ArrayList** para armazenar os dados

Este programa permitiu implementar e compreender o funcionamento das estruturas de dados **Pilha** e **Fila** utilizando **ArrayList** em Java.
A utilização de **funções separadas para cada operação** e a chamada dessas funções dentro da **função main()** torna o programa mais organizado e segue boas práticas de programação.

