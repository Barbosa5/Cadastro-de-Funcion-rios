package org.example;
import java.util.Scanner;

public class Padrao {
    float SALARIOB = 2000;
    private String nome;
    private String matricula;

    public Padrao(String nome, String matricula){
        this.nome = nome;
        this.matricula = matricula;
    }

    public Padrao() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void cadastro(){
        Scanner ler = new Scanner(System.in);
        System.out.print("Informe o nome do funcionário: ");
        this.nome = ler.nextLine();
        System.out.print("Informe a matrícula do funcionário: ");
        this.matricula = ler.nextLine();
    }

    public void exibir(){
        System.out.println(" ");
        System.out.println("------------------");
        System.out.println("Nome: "+this.nome);
        System.out.println("Matrícula: "+this.matricula);
        System.out.println("Salário fixo: "+this.SALARIOB);
    }
}
