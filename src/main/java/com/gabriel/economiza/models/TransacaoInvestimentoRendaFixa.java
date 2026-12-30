package com.gabriel.economiza.models;

import com.gabriel.economiza.exceptions.transacao.DataVencimentoException;
import com.gabriel.economiza.exceptions.transacao.NomeTituloInvalidoException;
import com.gabriel.economiza.exceptions.transacao.TaxaTituloInvalidaException;
import com.gabriel.economiza.models.enums.EnumTipoIndexador;
import com.gabriel.economiza.models.enums.EnumTipoInvestimento;
import com.gabriel.economiza.models.enums.EnumTipoOperacao;
import com.gabriel.economiza.models.enums.EnumTipoRendaFixa;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TransacaoInvestimentoRendaFixa extends TransacaoInvestimento {
    private Long idInvestimentoRendaFixa;
    private EnumTipoRendaFixa enumTipoRendaFixa;
    private String nomeTitulo;
    private EnumTipoIndexador indexador;
    private BigDecimal taxa;
    private LocalDateTime dataVencimento;

    /**Validar input de data vencimento passado no front e service**/
    public TransacaoInvestimentoRendaFixa(Long id, Usuario usuarioTransacao, EnumTipoOperacao enumTipoOperacao,
                                          LocalDateTime dataTransacao, BigDecimal valorTransacao,
                                          LocalDateTime dataVencimento,
                                          BigDecimal taxa, EnumTipoIndexador indexador,
                                          String nomeTitulo, EnumTipoRendaFixa enumTipoRendaFixa, Long idTransacaoInvestimento,
                                          Long idInvestimentoRendaFixa)
    {
        super(id, usuarioTransacao, enumTipoOperacao, dataTransacao, valorTransacao, EnumTipoInvestimento.RENDA_FIXA, idTransacaoInvestimento);
        setIdInvestimentoRendaFixa(idInvestimentoRendaFixa);
        setIndexador(indexador);
        setEnumTipoRendaFixa(enumTipoRendaFixa);
        setDataVencimento(dataVencimento);
        setTaxa(taxa);
        setNomeTitulo(nomeTitulo);
    }

    public void setIdInvestimentoRendaFixa(Long idInvestimentoRendaFixa) {
        this.idInvestimentoRendaFixa = idInvestimentoRendaFixa;
    }

    public void setEnumTipoRendaFixa(EnumTipoRendaFixa enumTipoRendaFixa) {
        this.enumTipoRendaFixa = enumTipoRendaFixa;
    }

    public void setNomeTitulo(String nomeTitulo) {
        if (nomeTitulo == null || nomeTitulo.isBlank()) throw new NomeTituloInvalidoException();
        this.nomeTitulo = nomeTitulo;
    }

    public void setIndexador(EnumTipoIndexador indexador) {
        this.indexador = indexador;
    }

    public void setTaxa(BigDecimal taxa) {
        if (taxa == null || taxa.compareTo(BigDecimal.ZERO) <= 0) throw new TaxaTituloInvalidaException();
        this.taxa = taxa;
    }

    public void setDataVencimento(LocalDateTime dataVencimento) {
        if (dataVencimento == null) throw new DataVencimentoException();
        this.dataVencimento = dataVencimento;
    }
}
