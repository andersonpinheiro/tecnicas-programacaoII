package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Padrão Observer (Subject / Publisher): gerencia a lista de observadores
 * (OuvinteMatricula) e publica o evento de nova matrícula.
 *
 * A publicação percorre uma cópia defensiva da lista e isola a execução de
 * cada ouvinte com tratamento de exceção para que a falha de uma reação nunca
 * interrompa as demais nem derrube o publicador.
 */
public class PublicadorMatricula {

    private final List<OuvinteMatricula> ouvintes = new ArrayList<>();

    public void registrar(OuvinteMatricula ouvinte) {
        if (ouvinte != null && !ouvintes.contains(ouvinte)) {
            ouvintes.add(ouvinte);
        }
    }

    public void remover(OuvinteMatricula ouvinte) {
        ouvintes.remove(ouvinte);
    }

    public void publicar(Matricula matricula) {
        List<OuvinteMatricula> copiaOuvintes = new ArrayList<>(ouvintes);
        for (OuvinteMatricula ouvinte : copiaOuvintes) {
            try {
                ouvinte.aoMatricular(matricula);
            } catch (RuntimeException e) {
                System.out.println("   [alerta-publicador] falha isolada no ouvinte "
                        + ouvinte.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}

