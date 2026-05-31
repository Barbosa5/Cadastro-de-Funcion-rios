package org.example;

import java.util.Scanner;

public class Producao extends Padrao{

    private int qtdP;
    private double vPecas;

    public Producao(String nome, String matricula, int qtdP, double vPecas){
        super(nome, matricula);
        this.qtdP = qtdP;
        this.vPecas = vPecas;
    }

    public Producao() {
    }

    public int getQtdP() {
        return qtdP;
    }

    public void setQtdP(int qtdP) {
        this.qtdP = qtdP;
    }

    public double getvPecas() {
        return vPecas;
    }

    public void setvPecas(double vPecas) {
        this.vPecas = vPecas;
    }

    public void cadastroP(){
        Scanner ler = new Scanner(System.in);
        super.cadastro();
        System.out.print("Informe a quantidade de peças produzidas: ");
        this.qtdP = ler.nextInt();
        System.out.print("Informe o valor das peças: ");
        this.vPecas = ler.nextDouble();
    }

    public void exibirP(){
        System.out.println(" ");
        System.out.println("------------------");
        super.exibir();
        System.out.println("Peças produzidas: "+this.qtdP);
        System.out.println("Valor das peças: R$ "+this.vPecas);
        System.out.println("Salário final: "+((this.qtdP*this.vPecas)+this.SALARIOB));
    }
}
