package siga;

import java.util.List;

/**
 * Padrão Adapter (Target): esta é a abstração que o nosso domínio
 * espera. O cliente (ex: ImportadorAlunos) vai depender desta interface
 * e nunca da implementação legada diretamente.
 */
public interface FonteDeAlunos {
    List<Aluno> buscarTodos();
}
