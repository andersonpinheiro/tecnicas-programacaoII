package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * Publicador de eventos (Subject / Publisher) do padrão Observer para matrículas.
 *
 * <p>Gerencia dinamicamente o conjunto de {@link OuvinteMatricula} registrados e
 * publica o evento com garantia de cópia defensiva e isolamento de falhas por ouvinte.</p>
 */
public class PublicadorMatricula {

    private final List<OuvinteMatricula> ouvintes = new ArrayList<>();

    /**
     * Inscreve um novo observador para receber eventos futuros de matrícula.
     *
     * <p>Chamadas com {@code null} ou com uma instância já registrada são ignoradas
     * de forma idempotente para evitar notificações duplicadas.</p>
     *
     * @param ouvinte observador a registrar
     */
    public void registrar(OuvinteMatricula ouvinte) {
        if (ouvinte != null && !ouvintes.contains(ouvinte)) {
            ouvintes.add(ouvinte);
        }
    }

    /**
     * Cancela a inscrição de um observador previamente registrado.
     *
     * @param ouvinte instância a remover da lista de assinantes
     */
    public void remover(OuvinteMatricula ouvinte) {
        ouvintes.remove(ouvinte);
    }

    /**
     * Notifica todos os observadores registrados sobre uma nova matrícula.
     *
     * <p>Percorre uma cópia defensiva da lista para evitar {@code ConcurrentModificationException}
     * e envolve cada invocação em {@code try/catch (RuntimeException)}, registrando a falha
     * sem abortar a notificação dos ouvintes subsequentes.</p>
     *
     * @param matricula matrícula efetivada a ser propagada aos observadores
     */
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
