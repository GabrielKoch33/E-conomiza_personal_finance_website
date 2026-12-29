import * as api from "../../api/api.js";
import { abrirFormularioMovimentacao } from "../../assets/components/formularios/formularios.js";
import { iniciarRegistros, porDataDecrescente } from "../../assets/components/registros/registros.js";
import { criar } from "../../utils/dom.js";
import { dentroDaFaixa, dentroDoPeriodo } from "../../utils/filtros.js";
import { formatarData, formatarDinheiro } from "../../utils/formatadores.js";
import { opcoes } from "../../utils/opcoes.js";

function celulaValor({ tipoOperacao, valorTransacao }) {
    const entrada = tipoOperacao === "ENTRADA";
    return criar("span", { class: entrada ? "valor_entrada" : "valor_saida" },
        `${entrada ? "+" : "−"} ${formatarDinheiro(valorTransacao)}`);
}

export async function iniciar(raiz) {
    let categorias = [];
    const nomeDaCategoria = (id) => categorias.find((categoria) => categoria.id === id)?.nome ?? "—";

    await iniciarRegistros(raiz, {
        buscar: async () => {
            const [movimentacoes, listaCategorias] = await Promise.all([api.listarMovimentacoes(), api.listarCategorias()]);
            categorias = listaCategorias;
            return movimentacoes.sort(porDataDecrescente);
        },
        idDe: (registro) => registro.idTransacao,
        celulas: (registro) => [
            formatarData(registro.dataTransacao),
            registro.descricao || "—",
            nomeDaCategoria(registro.idCategoria),
            opcoes.operacaoMovimentacao[registro.tipoOperacao],
            celulaValor(registro),
        ],
        filtros: {
            periodo: (registro, periodo) => dentroDoPeriodo(registro.dataTransacao, periodo),
            categoria: (registro, id) => String(registro.idCategoria) === id,
            valor: (registro, faixa) => dentroDaFaixa(registro.valorTransacao, faixa),
        },
        opcoesDosFiltros: () => ({ categoria: categorias.map(({ id, nome }) => [id, nome]) }),
        abrirFormulario: abrirFormularioMovimentacao,
        excluir: (registro) => api.excluirMovimentacao(registro.idTransacao),
        mensagemExclusao: (registro) =>
            `A transação "${registro.descricao || "sem descrição"}" de ${formatarDinheiro(registro.valorTransacao)} será excluída. Esta ação não pode ser desfeita.`,
    });
}
