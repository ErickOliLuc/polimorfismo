package br.edu.fatecpg.model;

public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    public Produto(String nome) {
        this.nome = nome;
    }

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void exibir() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println();
    }
}

/*3. Sobrecarga de construtores
Enunciado:
Crie uma classe chamada Produto com três construtores sobrecarregados:
O primeiro deve receber um nome do produto (String).
O segundo deve receber um nome e um preço (double).
O terceiro deve receber um nome, um preço e uma quantidade em estoque (int).
Instancie objetos da classe Produto utilizando cada um dos construtores e imprima as informações dos produtos.
Pergunta:
Discuta como a sobrecarga de construtores facilita a criação de objetos com diferentes conjuntos de informações, permitindo flexibilidade
na instânciação de objetos.

*/