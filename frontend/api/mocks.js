// Dados de EXEMPLO em memória (somem ao recarregar a página). Nada aqui é regra de negócio:
// o arquivo existe só para as telas funcionarem enquanto a API não está pronta.
import { paraDataIso, paraLocalDateTime } from "../utils/formatadores.js";

const hoje = new Date();
const hojeIso = paraDataIso(hoje);
let proximoId = 1000;

// Dia "dia" de "mesesAtras" meses atrás
function dataEm(mesesAtras, dia) {
    return paraLocalDateTime(paraDataIso(new Date(hoje.getFullYear(), hoje.getMonth() - mesesAtras, dia)));
}

const naoFutura = (registro) => registro.dataTransacao.slice(0, 10) <= hojeIso;
const somar = (lista, valor) => lista.reduce((total, item) => total + valor(item), 0);
const comSinal = (t) => (t.tipoOperacao === "ENTRADA" ? t.valorTransacao : -t.valorTransacao);

// ------------------------------------------------------------------------- Dados
const categorias = [
    ["Salário"], ["Alimentação"], ["Transporte"], ["Saúde"],
    ["Educação"], ["Assinaturas"], ["Conta de Energia"], ["Sem Categoria"],
].map(([nome, tipo], i) =>
            ({ id: i + 1, nome, tipo, padrao: true, dataCriacao: null }));

categorias.push(
    { id: 9, nome: "Freelance", padrao: false},
    { id: 10, nome: "Pets", padrao: false },
    { id: 11, nome: "Lazer", padrao: false },
);
const SEM_CATEGORIA = 8;

const modelosMensais = [
    // dia, descrição, idCategoria, operação, meio, valores do mês mais antigo ao atual
    [1, "Saldo inicial", 8, "ENTRADA", "TRANSFERENCIA", [2500, 0, 0, 0, 0, 0]],
    [1, "Salário", 1, "ENTRADA", "TRANSFERENCIA", [4200, 4200, 4200, 4500, 4500, 4500]],
    [2, "Mercado", 2, "SAIDA", "DEBITO", [820.4, 910.15, 765.9, 988.3, 870.25, 1034.7]],
    [2, "Conta de luz", 7, "SAIDA", "BOLETO", [182.3, 175.8, 201.45, 214.9, 230.1, 246.75]],
    [3, "Streaming", 6, "SAIDA", "CREDITO", [55.9, 55.9, 55.9, 59.9, 59.9, 59.9]],
    [4, "Combustível", 3, "SAIDA", "CREDITO", [320, 280, 350.5, 300, 410.2, 290]],
    [6, "Site para cliente", 9, "ENTRADA", "PIX", [0, 850, 0, 1200, 0, 600]],
    [8, "Curso de Spring Boot", 5, "SAIDA", "CREDITO", [0, 1890, 0, 189.9, 189.9, 189.9]],
    [10, "Ração e veterinário", 10, "SAIDA", "PIX", [140, 380, 140, 155, 155, 290]],
    [15, "Cinema e jantar", 11, "SAIDA", "CREDITO", [210, 460, 185.5, 240, 320, 275.8]],
];
const movimentacoes = modelosMensais.flatMap(([dia, descricao, idCategoria, tipoOperacao, meioDePagamento, valores]) =>
    valores.map((valorTransacao, i) => ({
        idTransacao: proximoId++, tipoTransacao: "MOVIMENTACAO", tipoOperacao, descricao, idCategoria,
        meioDePagamento, valorTransacao, dataTransacao: dataEm(5 - i, dia),
    })),
).filter((t) => t.valorTransacao > 0 && naoFutura(t));

const cofrinhos = [
    { id: 1, nome: "Viagem para o Chile", descricao: "", dataCriacao: dataEm(5, 10), valorAlvo: 5000 },
    { id: 2, nome: "Notebook novo", descricao: "", dataCriacao: dataEm(3, 5), valorAlvo: 4500 },
    { id: 3, nome: "Reserva de emergência", descricao: "Para imprevistos", dataCriacao: dataEm(5, 2), valorAlvo: null },
];

const transacoesCofrinho = [
    [5, 10, 1, "ENTRADA", 500, "Primeiro depósito"], [4, 10, 1, "ENTRADA", 700, "Depósito mensal"],
    [3, 10, 1, "ENTRADA", 900, "Depósito mensal"], [2, 10, 1, "ENTRADA", 650, "Depósito mensal"],
    [1, 10, 1, "ENTRADA", 500, "Depósito mensal"], [3, 5, 2, "ENTRADA", 600, "Primeiro depósito"],
    [2, 5, 2, "ENTRADA", 750, "Venda do notebook antigo"], [1, 5, 2, "SAIDA", 200, "Conserto do celular"],
    [5, 2, 3, "ENTRADA", 800, "Reserva inicial"], [3, 2, 3, "ENTRADA", 400, "Reforço"],
    [1, 20, 3, "SAIDA", 150, "Farmácia"],
].map(([meses, dia, idCofrinho, tipoOperacao, valorTransacao, descricao]) => ({
    idTransacao: proximoId++, tipoTransacao: "COFRINHO", tipoOperacao, idCofrinho, valorTransacao, descricao,
    dataTransacao: dataEm(meses, dia),
}));

const investimentos = [
    ["ACAO", "ITSA4", 40, 412.8, 5], ["ACAO", "PETR4", 10, 372.5, 4], ["ACAO", "WEGE3", 8, 406.4, 3],
    ["ACAO", "BBAS3", 12, 318.6, 2], ["FII", "MXRF11", 45, 441, 5], ["FII", "HGLG11", 2, 318.4, 4],
    ["FII", "KNRI11", 2, 276.9, 3], ["FII", "XPML11", 3, 312.3, 1], ["ACAO", "ITSA4", 20, 215.4, 1],
].map(([tipoRendaVariavel, ticker, quantidadeComprada, valorTransacao, meses]) => ({
    idTransacao: proximoId++, tipoTransacao: "INVESTIMENTO", tipoOperacao: "ENTRADA",
    tipoInvestimento: "RENDA_VARIAVEL", tipoRendaVariavel, ticker, quantidadeComprada, valorTransacao,
    dataTransacao: dataEm(meses, 12),
}));
investimentos.push(
    {
        idTransacao: proximoId++, tipoTransacao: "INVESTIMENTO", tipoOperacao: "ENTRADA",
        tipoInvestimento: "RENDA_FIXA", tipoRendaFixa: "CDB", nomeTitulo: "CDB Banco Exemplo", indexador: "CDI",
        taxa: 110, valorTransacao: 1000, dataTransacao: dataEm(4, 18), dataVencimento: dataEm(-24, 18),
    },
    {
        idTransacao: proximoId++, tipoTransacao: "INVESTIMENTO", tipoOperacao: "ENTRADA",
        tipoInvestimento: "CRIPTO", ticker: "BTC", quantidade: 0.0008, valorTransacao: 420,
        dataTransacao: dataEm(2, 18),
    },
);

// ------------------------------------------------------------- CRUD em memória
const copiar = (lista) => lista.map((item) => ({ ...item }));

function atualizar(lista, chave, id, dados) {
    const item = lista.find((candidato) => candidato[chave] === id);
    if (!item) throw new Error("Registro não encontrado.");
    Object.assign(item, dados);
}

function remover(lista, chave, id) {
    const indice = lista.findIndex((candidato) => candidato[chave] === id);
    if (indice === -1) throw new Error("Registro não encontrado.");
    lista.splice(indice, 1);
}

export const listarMovimentacoes = () => copiar(movimentacoes);
export const criarMovimentacao = (dto) =>
    void movimentacoes.push({ idTransacao: proximoId++, tipoTransacao: "MOVIMENTACAO", ...dto });
export const atualizarMovimentacao = (id, dto) => atualizar(movimentacoes, "idTransacao", id, dto);
export const excluirMovimentacao = (id) => remover(movimentacoes, "idTransacao", id);

export const listarCategorias = () => categorias.map((categoria) => ({
    ...categoria,
    lancamentos: movimentacoes.filter((t) => t.idCategoria === categoria.id).length,
}));
export const criarCategoria = (dto) =>
    void categorias.push({ id: proximoId++, padrao: false, dataCriacao: paraLocalDateTime(hojeIso), ...dto });
export const atualizarCategoria = (id, dto) => atualizar(categorias, "id", id, dto);
export const excluirCategoria = (id) => {
    remover(categorias, "id", id);
    for (const t of movimentacoes) if (t.idCategoria === id) t.idCategoria = SEM_CATEGORIA;
};

export const listarCofrinhos = () => cofrinhos.map((cofrinho) => ({
    ...cofrinho,
    valorAtual: somar(transacoesCofrinho.filter((t) => t.idCofrinho === cofrinho.id), comSinal),
}));
export const listarTransacoesCofrinho = () => copiar(transacoesCofrinho);
export const criarTransacaoCofrinho = (dto) =>
    void transacoesCofrinho.push({ idTransacao: proximoId++, tipoTransacao: "COFRINHO", ...dto });
export const atualizarTransacaoCofrinho = (id, dto) => atualizar(transacoesCofrinho, "idTransacao", id, dto);
export const excluirTransacaoCofrinho = (id) => remover(transacoesCofrinho, "idTransacao", id);

export const listarInvestimentos = () => copiar(investimentos);
export const criarInvestimento = (tipoInvestimento, dto) =>
    void investimentos.push({ idTransacao: proximoId++, tipoTransacao: "INVESTIMENTO", tipoInvestimento, ...dto });
export const atualizarInvestimento = (_tipo, id, dto) => atualizar(investimentos, "idTransacao", id, dto);
export const excluirInvestimento = (_tipo, id) => remover(investimentos, "idTransacao", id);

// ------------------------------------------------------------- Valores derivados
export function listarAtivos() {
    const ativos = new Map();
    for (const t of investimentos) {
        if (t.tipoInvestimento === "RENDA_FIXA") continue;
        const tipo = t.tipoRendaVariavel ?? "CRIPTO";
        const chave = `${tipo}:${t.ticker}`;
        const ativo = ativos.get(chave) ?? { ticker: t.ticker, tipo, saldo: 0, comprado: 0, pago: 0 };
        const quantidade = t.quantidadeComprada ?? t.quantidade;
        if (t.tipoOperacao === "ENTRADA") {
            ativo.saldo += quantidade;
            ativo.comprado += quantidade;
            ativo.pago += t.valorTransacao;
        } else {
            ativo.saldo -= quantidade;
        }
        ativos.set(chave, ativo);
    }
    return [...ativos.values()].filter((ativo) => ativo.saldo > 0).map(({ ticker, tipo, saldo, comprado, pago }) => {
        const precoMedio = comprado ? pago / comprado : 0;
        return { ticker, tipo, quantidade: saldo, precoMedio, total: precoMedio * saldo };
    });
}

export function buscarResumo() {
    const emCofrinhos = somar(transacoesCofrinho, comSinal);
    const emInvestimentos = somar(investimentos, comSinal);
    return { saldo: somar(movimentacoes, comSinal) - emCofrinhos - emInvestimentos, emCofrinhos, emInvestimentos };
}

export const buscarUsuario = () => ({ nome: "Perfil", username: "perfil" });

export function buscarDashboard() {
    const meses = [5, 4, 3, 2, 1, 0].map((mesesAtras) => dataEm(mesesAtras, 1).slice(0, 7));
    const mesDe = (t) => t.dataTransacao.slice(0, 7);
    const ate = (lista, mes) => somar(lista.filter((t) => mesDe(t) <= mes), comSinal);
    const doTipo = (mes, tipo) =>
        somar(movimentacoes.filter((t) => mesDe(t) === mes && t.tipoOperacao === tipo), (t) => t.valorTransacao);

    return {
        evolucaoSaldo: meses.map((mes) => ({
            mes,
            saldo: ate(movimentacoes, mes) - ate(transacoesCofrinho, mes) - ate(investimentos, mes),
        })),
        entradasSaidas: meses.map((mes) => ({
            mes, entradas: doTipo(mes, "ENTRADA"), saidas: doTipo(mes, "SAIDA"),
        })),
        gastosPorCategoria: categorias.map(({ id, nome }) => ({
            categoria: nome,
            valor: somar(
                movimentacoes.filter((t) => t.idCategoria === id && t.tipoOperacao === "SAIDA"),
                (t) => t.valorTransacao,
            ),
        })).filter((gasto) => gasto.valor > 0),
    };
}
