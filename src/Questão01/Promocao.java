package Questao02;

// PEÇA 1 — interface
interface PromocaoStrategy {
    double calcular(double valor);
}

// PEÇA 2 — classes concretas
class DescontoPercentual implements PromocaoStrategy {
    public double calcular(double valor) {
        return valor * 0.9;
    }
}

class FreteGratis implements PromocaoStrategy {
    public double calcular(double valor) {
        return valor;
    }
}

class Cashback implements PromocaoStrategy {
    public double calcular(double valor) {
        return valor - (valor * 0.05);
    }
}

// PEÇA 3 — contexto
class CarrinhoService {
    private PromocaoStrategy strategy;

    public void setStrategy(PromocaoStrategy s) {
        this.strategy = s;
    }

    public double calcularTotal(double valor) {
        return strategy.calcular(valor);
    }
}

// EXECUÇÃO
class Main {
    public static void main(String[] args) {
        CarrinhoService carrinho = new CarrinhoService();

        carrinho.setStrategy(new DescontoPercentual());
        System.out.println(carrinho.calcularTotal(100)); // 90.0

        carrinho.setStrategy(new FreteGratis());
        System.out.println(carrinho.calcularTotal(100)); // 100.0

        carrinho.setStrategy(new Cashback());
        System.out.println(carrinho.calcularTotal(100)); // 95.0
    }
}


