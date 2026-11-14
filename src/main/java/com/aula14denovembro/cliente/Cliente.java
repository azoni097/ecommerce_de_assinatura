package com.aula14denovembro.cliente;

import java.util.Scanner;

public class Cliente {
    String nome;
    String dataNascimento;
    String email;
    String celular;
    String endereco;
    Scanner leitor = new Scanner(System.in);

    public void cadastrarCliente(){
        
        System.out.println("Informe os dados para cadastro:");
        System.out.println("Nome:");
        nome = leitor.nextLine();
        System.out.println("Celular:");
        celular = leitor.nextLine();
        System.out.println("Data de Nascimento aaaa-mm-dd:");
        dataNascimento = leitor.nextLine();
        System.out.println("E-mail:");
        email = leitor.nextLine();
        System.out.println("Endereço:");
        endereco = leitor.nextLine();

        System.out.println("\nO(a) cliente " + nome + " foi registrado(a) com sucesso!");
        System.out.println("Nome: " + nome);
        System.out.println("Telefone: " + celular);
        System.out.println("Data de Nascimento " + dataNascimento);
        System.out.println("Email: " + email);
        System.out.println("Endereço: " + endereco);   
    }

    public void cadastrarCliente(String planoEscolhido) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cadastrarCliente'");
    }
}
