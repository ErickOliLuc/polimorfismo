
package br.edu.fatecpg.view;

import br.edu.fatecpg.model.Conversor;
import br.edu.fatecpg.model.Pagamento;
import br.edu.fatecpg.model.PagamentoBoleto;
import br.edu.fatecpg.model.PagamentoCartao;
import br.edu.fatecpg.model.Produto;

public class Main {

    public static void main(String[] args) {

        // Questão 3 - Produto
        Produto p1 = new Produto("Mouse");
        Produto p2 = new Produto("Teclado", 150.0);
        Produto p3 = new Produto("Monitor", 800.0, 10);

        p1.exibir();
        p2.exibir();
        p3.exibir();

        // Questão 4 - Pagamento
        Pagamento pagamento1 = new PagamentoCartao();
        Pagamento pagamento2 = new PagamentoBoleto();

        pagamento1.processarPagamento();
        pagamento2.processarPagamento();

        // Questão 5 - Conversor
        Conversor c = new Conversor();

        System.out.println(c.converter(30.0));
        System.out.println(c.converter(10));
        
    }
}

/*Pergunta:
Discuta como a sobrecarga de construtores facilita a criação de objetos com diferentes conjuntos
de informações, permitindo flexibilidade na instânciação de objetos.

resposta: por que ela pode criar objetos de uma mesma classe utilizando diferentes conjuntos de informações

Pergunta:
Como o polimorfismo por sobrescrita facilita a implementação de diferentes formas de pagamento
dentro de um sistema sem alterar o código da classe base?

resposta: por que ela permite que diferentes classes implementem o mesmo método de maneiras diferentes, assim cada forma de pagamento
resposde de sua maneira

Pergunta:
Explique como a sobrecarga de métodos permite implementar várias versões do método converter(),
mesmo com diferentes tipos de dados e funcionalidades

resposta: no caso do conversor, o Java identifica qual método utilizar de acordo com o tipo de dado recebido*/
