package siga;

import java.util.ArrayList;
import java.util.List;

/**
 * DESLIZE 1 (parte A) — conversão do formato legado feita aqui dentro.
 * DESLIZE 2 — depende da CLASSE CONCRETA SecretariaLegadoWS, e não de uma abstração.
 *
 * CORREÇÃO: Após a implementação do Adapter, esta classe passa a depender
 * apenas da abstração (FonteDeAlunos), desconhecendo o serviço legado e a 
 * regra de formatação dos dados.
 */
public class ImportadorAlunos {

    private final FonteDeAlunos fonteDeAlunos;
    private final AlunoDAO dao;

    public ImportadorAlunos(FonteDeAlunos fonteDeAlunos, AlunoDAO dao) {
        this.fonteDeAlunos = fonteDeAlunos;
        this.dao = dao;
    }

    public int importar() {
        int importados = 0;
        for (Aluno aluno : fonteDeAlunos.buscarTodos()) {
            dao.inserir(aluno);
            importados++;
        }
        return importados;
    }
}
