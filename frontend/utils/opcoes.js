// Rótulos dos enums do backend. As chaves são exatamente os nomes dos enums em Java.
// No HTML, use data-opcoes="<nome da lista>" para preencher um select ou alternador.

export const opcoes = {
    operacaoMovimentacao: { ENTRADA: "Entrada", SAIDA: "Saída" },

    // A CONFIRMAR: o backend só tem ENTRADA/SAIDA. Aqui, ENTRADA = dinheiro entrando
    // no cofrinho/investimento. Se a sua regra for a inversa, troque só estas duas linhas.
    operacaoCofrinho: { ENTRADA: "Guardar", SAIDA: "Resgatar" },
    operacaoInvestimento: { ENTRADA: "Compra", SAIDA: "Venda" },

    meioDePagamento: {
        PIX: "Pix",
        DINHEIRO_VIVO: "Dinheiro vivo",
        TRANSFERENCIA: "Transferência",
        DEBITO: "Débito",
        CREDITO: "Crédito",
        BOLETO: "Boleto",
        CHEQUE: "Cheque",
    },

    tipoInvestimento: { RENDA_FIXA: "Renda Fixa", RENDA_VARIAVEL: "Renda Variável", CRIPTO: "Criptomoeda" },
    siglaInvestimento: { RENDA_FIXA: "RF", RENDA_VARIAVEL: "RV", CRIPTO: "Cripto" },
    tipoRendaVariavel: { ACAO: "Ação", FII: "FII", ETF: "ETF" },
    tipoRendaFixa: {
        CDB: "CDB", LCI: "LCI", LCA: "LCA", CRI: "CRI", CRA: "CRA", LC: "LC", LF: "LF", DEBENTURE: "Debêntures",
    },
    indexador: { SELIC: "Selic", IPCA: "IPCA", CDI: "CDI", PRE_FIXADO: "Pré-Fixado" },

    periodo: {
        MES_ATUAL: "Este mês",
        MES_PASSADO: "Mês passado",
        ULTIMOS_3_MESES: "Últimos 3 meses",
        ANO_ATUAL: "Este ano",
    },
    faixaValor: {
        "0-100": "Até R$ 100",
        "100-500": "R$ 100 a R$ 500",
        "500-1000": "R$ 500 a R$ 1.000",
        "1000-": "Acima de R$ 1.000",
    },
    origemCategoria: { PADRAO: "Padrão", ESPECIFICO: "Específico" },
};

export function preencherSelect(select, pares) {
    for (const [valor, rotulo] of pares) select.append(new Option(rotulo, valor));
}

export function preencherOpcoes(raiz) {
    for (const elemento of raiz.querySelectorAll("[data-opcoes]")) {
        const pares = Object.entries(opcoes[elemento.dataset.opcoes]);
        if (elemento.tagName === "SELECT") preencherSelect(elemento, pares);
        else preencherAlternador(elemento, pares);
    }
}

function preencherAlternador(alternador, pares) {
    pares.forEach(([valor, rotulo], indice) => {
        const radio = document.createElement("input");
        radio.type = "radio";
        radio.name = alternador.dataset.nome;
        radio.value = valor;
        radio.defaultChecked = indice === 0;

        const texto = document.createElement("span");
        texto.textContent = rotulo;

        const label = document.createElement("label");
        label.append(radio, texto);
        alternador.append(label);
    });
}
