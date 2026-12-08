package com.aula14denovembro.planos;

public class Plano {
    String planoEscolhido;
    String regraPeriodo;
    Double valorBase;

    Double porcentagem_desconto;
    Double desconto;
    Double mensalidade;

    String[] plano = {"Mensal", "Semestral", "Anual"}; //Precisa sempre ser do mesmo tipo
    public Double[] precosPlanos = {56.23, 169.56, 256.23};

    public void exibirCatalogoPlanos(){
        System.out.println("\n" + plano[0] + " R$" + precosPlanos[0]);
        System.out.println(plano[1] + " R$" + precosPlanos[1]);
        System.out.println(plano[2] + " R$" + precosPlanos[2] + "\n");
    }

    public void planoCadastrado(){
        System.out.println("Plano Contratado: " + planoEscolhido);

        porcentagem_desconto = 0.2;
        desconto = precosPlanos[2] * porcentagem_desconto;
        mensalidade = precosPlanos[2] - desconto;

        if(planoEscolhido.equalsIgnoreCase("Anual")){
            System.out.println("Você possui acesso liberado aos produtos premiuns!");
        }
                
    }
}