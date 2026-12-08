package com.aula14denovembro.assinatura;

import com.aula14denovembro.planos.Plano;
import java.time.LocalDate;

public class Assinatura {
    String plano;
    LocalDate dataInicio;
    Double desconto; 

    public void cadastrarassinatura(String plano){
        System.out.println(plano);
    }

    public void assinaturaAtual(String planoEscolhido){

        Plano plano = new Plano();
        plano.planoCadastrado();
        
        boolean assinaturaAnual = planoEscolhido.equalsIgnoreCase("Anual");
                        
        if(assinaturaAnual){
            desconto = 0.2;
            System.out.printf("Você recebeu um desconto de 20%! Valor atual do plano: R$%.2f", plano.precosPlanos[2] * 0.2);
            
        } else {
            System.out.println("O seu plano não possui nenhum desconto atualmente.");
            desconto = 0.0;
        }
    }

}