// ============================================================================
//  CAMADA DE COMUNICAÇÃO COM O BACKEND — este é o único arquivo JS que você edita.
//
//  Hoje cada função devolve dados de exemplo (mocks.js). Para ligar a API, troque o
//  corpo da função pelo seu fetch e mantenha o formato de retorno do comentário.
//  Os nomes seguem os seus DTOs. "+ campo" marca o que a tela usa e o DTO ainda não tem.
//
//  Para mostrar um erro ao usuário, lance: throw new Error("mensagem").
//  Nos formulários ela aparece dentro do modal; nas listagens, no lugar do conteúdo.
//
//  Quando todas as funções usarem fetch, apague mocks.js e o import abaixo.
// ============================================================================
import * as mocks from "./mocks.js";

// ---------------------------------------------------------------- Topo do sistema
// { saldo, emCofrinhos, emInvestimentos }
export async function buscarResumo() {
    return mocks.buscarResumo();
}

// UsuarioResponseDTO: { nome, username }
export async function buscarUsuario() {
    return mocks.buscarUsuario();
}

// --------------------------------------------------------------------- Dashboards
// {
//   evolucaoSaldo:      [{ mes: "2026-12", saldo }],
//   entradasSaidas:     [{ mes: "2026-12", entradas, saidas }],
//   gastosPorCategoria: [{ categoria, valor }]
// }
export async function buscarDashboard() {
    return mocks.buscarDashboard();
}

// ------------------------------------------------------------------ Movimentações
// [TransacaoMovimentacaoResponseDTO]
export async function listarMovimentacoes() {
    return mocks.listarMovimentacoes();
}

// dto: TransacaoMovimentacaoRequestDTO
export async function criarMovimentacao(dto) {
    return mocks.criarMovimentacao(dto);
}

export async function atualizarMovimentacao(idTransacao, dto) {
    return mocks.atualizarMovimentacao(idTransacao, dto);
}

export async function excluirMovimentacao(idTransacao) {
    return mocks.excluirMovimentacao(idTransacao);
}

// --------------------------------------------------------------------- Categorias
// [{ id, nome, padrao, + tipo: "ENTRADA" | "SAIDA", + lancamentos, + dataCriacao }]
export async function listarCategorias() {
    return mocks.listarCategorias();
}

// dto: { nome, + tipo }  (padrao e usuarioCriador ficam por conta do backend)
export async function criarCategoria(dto) {
    return mocks.criarCategoria(dto);
}

export async function atualizarCategoria(id, dto) {
    return mocks.atualizarCategoria(id, dto);
}

export async function excluirCategoria(id) {
    return mocks.excluirCategoria(id);
}

// ---------------------------------------------------------------------- Cofrinhos
// [CofrinhoResponseDTO + valorAtual, + valorAlvo (null quando não há meta), + descricao]
export async function listarCofrinhos() {
    return mocks.listarCofrinhos();
}

// [TransacaoCofrinhoResponseDTO + descricao]
export async function listarTransacoesCofrinho() {
    return mocks.listarTransacoesCofrinho();
}

// dto: TransacaoCofrinhoRequestDTO + descricao
export async function criarTransacaoCofrinho(dto) {
    return mocks.criarTransacaoCofrinho(dto);
}

export async function atualizarTransacaoCofrinho(idTransacao, dto) {
    return mocks.atualizarTransacaoCofrinho(idTransacao, dto);
}

export async function excluirTransacaoCofrinho(idTransacao) {
    return mocks.excluirTransacaoCofrinho(idTransacao);
}

// ------------------------------------------------------------------ Investimentos
// Posição atual por ativo:
// [{ ticker, tipo: "ACAO" | "FII" | "ETF" | "CRIPTO", quantidade, precoMedio, total }]
export async function listarAtivos() {
    return mocks.listarAtivos();
}

// Os três ResponseDTOs (renda fixa, renda variável e cripto) juntos em uma lista;
// a tela os distingue por tipoInvestimento.
export async function listarInvestimentos() {
    return mocks.listarInvestimentos();
}

// tipoInvestimento: "RENDA_FIXA" | "RENDA_VARIAVEL" | "CRIPTO" -> use para escolher a rota.
// dto: o RequestDTO correspondente a esse tipo.
export async function criarInvestimento(tipoInvestimento, dto) {
    return mocks.criarInvestimento(tipoInvestimento, dto);
}

export async function atualizarInvestimento(tipoInvestimento, idTransacao, dto) {
    return mocks.atualizarInvestimento(tipoInvestimento, idTransacao, dto);
}

export async function excluirInvestimento(tipoInvestimento, idTransacao) {
    return mocks.excluirInvestimento(tipoInvestimento, idTransacao);
}
