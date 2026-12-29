import * as api from "../../api/api.js";
import { abrirFormularioCategoria } from "../../assets/components/formularios/formularios.js";
import { iniciarRegistros } from "../../assets/components/registros/registros.js";
import { criar } from "../../utils/dom.js";
import { formatarData } from "../../utils/formatadores.js";
import { opcoes } from "../../utils/opcoes.js";

const origemDe = (categoria) => (categoria.padrao ? "PADRAO" : "ESPECIFICO");

export async function iniciar(raiz) {
    await iniciarRegistros(raiz, {
        // Padrão primeiro, depois as criadas pelo usuário
        buscar: async () => (await api.listarCategorias()).sort((a, b) => Number(b.padrao) - Number(a.padrao)),
        idDe: (categoria) => categoria.id,
        celulas: (categoria) => [
            criar("span", { class: "icone_categoria", "aria-hidden": "true" }, categoria.nome.charAt(0).toUpperCase()),
            categoria.nome,
            opcoes.operacaoMovimentacao[categoria.tipo] ?? "—",
            String(categoria.lancamentos ?? "—"),
            categoria.padrao ? "Sistema" : formatarData(categoria.dataCriacao),
        ],
        grupoDe: (categoria) => opcoes.origemCategoria[origemDe(categoria)],
        filtros: {
            nome: (categoria, id) => String(categoria.id) === id,
            tipo: (categoria, tipo) => categoria.tipo === tipo,
            origem: (categoria, origem) => origemDe(categoria) === origem,
        },
        opcoesDosFiltros: (categorias) => ({ nome: categorias.map(({ id, nome }) => [id, nome]) }),
        // Categorias padrão são globais: o usuário não edita nem exclui
        podeAlterar: (categoria) => !categoria.padrao,
        abrirFormulario: abrirFormularioCategoria,
        excluir: (categoria) => api.excluirCategoria(categoria.id),
        mensagemExclusao: (categoria) =>
            `A categoria "${categoria.nome}" será excluída e as transações dela passarão para "Sem Categoria". Esta ação não pode ser desfeita.`,
    });
}
