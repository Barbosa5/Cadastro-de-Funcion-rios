package org.example;

import java.util.Scanner;

public class Comissionado extends Padrao{
    private double valorV;
    private double percentual;

    public Comissionado(String nome, String matricula, double valorV, double percentual){
        super(nome,matricula);
        this.valorV = valorV;
        this.percentual = percentual;
    }

    public Comissionado() {
    }

    public double getValorV() {
        return valorV;
    }

    public void setValorV(double valorV) {
        this.valorV = valorV;
    }

    public double getPercentual() {
        return percentual;
    }

    public void setPercentual(double percentual) {
        this.percentual = percentual;
    }

    public void cadastroC(){
        Scanner ler = new Scanner(System.in);
        super.cadastro();
        System.out.print("Informe o valor total das vendas: R$ ");
        this.valorV = ler.nextDouble();
        System.out.print("Informe o percentual de comissão: ");
        this.percentual = ler.nextDouble();
    }

    public void exibirC(){
        System.out.println(" ");
        System.out.println("------------------");
        super.exibir();
        System.out.println("Valor das vendas: "+this.valorV);
        System.out.println("Percentual de comissão: "+this.percentual+"%");
        System.out.println("Salário final: "+((this.valorV*this.percentual/100)+this.SALARIOB));
    }
}
