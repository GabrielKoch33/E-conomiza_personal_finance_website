package com.gabriel.prototype.repositories;

import java.util.List;

public abstract class RepositorySupport {
    protected final String tabela;
    protected final List<String> colunas;

    public String getTabela() {
        return this.tabela;
    }

    public List<String> getColunas() {
        return List.copyOf(colunas);
    }

    protected RepositorySupport (String tabela,
                                 List<String> colunas)
    {
        this.tabela  = tabela;
        this.colunas = colunas;
    }
}
