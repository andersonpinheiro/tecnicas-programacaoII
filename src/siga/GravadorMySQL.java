package siga;

/**
 * Implementação concreta de persistência no MySQL desacoplada via interface (DIP).
 */
public class GravadorMySQL implements MatriculaRepositorio {

    @Override
    public void gravar(String dados) {
        System.out.println("[MySQL] Gravando: " + dados);
    }
}