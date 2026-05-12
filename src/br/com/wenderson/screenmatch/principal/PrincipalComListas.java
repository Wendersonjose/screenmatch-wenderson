package br.com.wenderson.screenmatch.principal;

import br.com.wenderson.screenmatch.modelos.Filme;
import br.com.wenderson.screenmatch.modelos.Serie;
import br.com.wenderson.screenmatch.modelos.Titulo;

import java.util.ArrayList;

public class PrincipalComListas {

    public static void main(String[] args) {

        Filme outro = new Filme("John Wick",2014);
        outro.avalia(6);
        Filme favorito = new Filme("The Matrix",1999);
        favorito.avalia(8);
        var filmeDoPaulo = new Filme("Dogville",2016);
        filmeDoPaulo.avalia(9);
        Filme outroFilme = new Filme("Avatar",2023);
        outroFilme.avalia(10);
        Filme meuFilme = new Filme("O poderoso chefão",1970);
        meuFilme.avalia(9);
        Serie lost = new Serie("Lost",2000);
        Serie serie = new Serie("La Casa de Papel",2017);

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(filmeDoPaulo);
        lista.add(meuFilme);
        lista.add(outroFilme);
        lista.add(lost);
        lista.add(serie);

        for(Titulo item : lista){
            System.out.println(item);
            if (item instanceof Filme filme && filme.getClassificacao() > 2){
                System.out.println("Classificação: " + filme.getClassificacao());
            }


        }


    }
}
