package org.example;

import java.util.Scanner;
import java.util.ArrayList;

public class A3 {
    public static void main() {

        int op,total=0;
        ArrayList<Padrao> Npadrao = new ArrayList();
        ArrayList<Comissionado> Ncomissionado = new ArrayList();
        ArrayList<Producao> Nproducao = new ArrayList();

        do{
            op = menu();
            if (op<4 && op>0){
                total++;
            }
            switch (op) {
                case 1:
                    Padrao p = new Padrao();
                    p.cadastro();
                    Npadrao.add(p);
                break;
                case 2:
                    Comissionado c = new Comissionado();
                    c.cadastroC();
                    Ncomissionado.add(c);
                break;
                case 3:
                    Producao pr = new Producao();
                    pr.cadastroP();
                    Nproducao.add(pr);
                break;
                case 4:
                    System.out.println(" ");
                    System.out.println("Número de funcionários cadastrados: "+total);
                    for(Padrao cad:Npadrao){
                        cad.exibir();
                    }
                    for(Comissionado cad:Ncomissionado){
                        cad.exibirC();
                    }
                    for(Producao cad:Nproducao){
                        cad.exibirP();
                    }
                break;
                case 0:
                    System.out.println("Sistema finalizado!");
                break;
                default: System.out.println("Opçâo Inválida");
            }
        }while(op!=0);
    }

    public static int menu(){
        System.out.println(" --------------------------------------");
        System.out.println("|      Cadastro de Funcionários        |");
        System.out.println("|--------------------------------------|");
        System.out.println("|1) Funcionário Padrão                 |");
        System.out.println("|2) Funcionário Comissionado           |");
        System.out.println("|3) Funcionário Produção               |");
        System.out.println("|4) Gerar Folha de Pagamaneto          |");
        System.out.println("|0) Sair                               |");
        System.out.println(" --------------------------------------");
        System.out.print("Digite sua opcao: ");

        int opcao;
        Scanner ler = new Scanner(System.in);
        opcao = ler.nextInt();
        return  opcao;
    }
}
