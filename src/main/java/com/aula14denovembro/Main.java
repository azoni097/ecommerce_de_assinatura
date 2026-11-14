package com.aula14denovembro;

import java.io.*;
import java.util.Scanner;
import java.util.Arrays;
import java.math.BigDecimal;

import com.aula14denovembro.cliente.Cliente;
import com.aula14denovembro.planos.Plano;
import com.aula14denovembro.assinatura.Assinatura;

public class Main {
    public static void main(String[] args) throws Exception {
        
        Scanner input_dados = new Scanner(System.in);
        Cliente cliente = new Cliente();
        cliente.cadastrarCliente();       
    
        Plano plano = new Plano();
        plano.exibirCatalogoPlanos();

        Scanner input_planoContratado = new Scanner(System.in);
        //planoEscolhido = input_planoContratado.nextLine();
        plano.planoCadastrado();
        
        
    }

}