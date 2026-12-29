// Comportamento comum às telas de registros: filtros, seleção de linha,
// novo/editar/excluir e paginação. O HTML fica em cada página; aqui os elementos
// são encontrados por data-filtro, data-acao, data-linhas e data-paginacao.
import { criar } from "../../../utils/dom.js";
import { preencherOpcoes, preencherSelect } from "../../../utils/opcoes.js";
import { confirmarExclusao } from "../modal/modal.js";
import { desenharPaginacao } from "../paginacao/paginacao.js";

export const EVENTO_DADOS_ALTERADOS = "dados-alterados";

// Avisa o layout para atualizar saldo, cofrinhos e investimentos no topo.
export function avisarDadosAlterados() {
    document.dispatchEvent(new CustomEvent(EVENTO_DADOS_ALTERADOS));
}

/*
 * config:
 *   buscar()                  -> Promise com a lista de registros, já na ordem de exibição
 *   idDe(registro)            -> identificador único
 *   celulas(registro)         -> conteúdo de cada coluna (texto ou elemento)
 *   filtros                   -> { nomeDoFiltro: (registro, valorEscolhido) => boolean }
 *   opcoesDosFiltros(lista)   -> { nomeDoFiltro: [[valor, rótulo]] }  (opcional, opções vindas dos dados)
 *   abrirFormulario(registro) -> Promise<boolean>; registro é null ao criar
 *   excluir(registro)         -> Promise
 *   mensagemExclusao(registro)-> texto da confirmação
 *   podeAlterar(registro)     -> boolean (opcional)
 *   grupoDe(registro)         -> título do grupo (opcional)
 */
export async function iniciarRegistros(raiz, config) {
    const LINHAS_POR_PAGINA = 8;
    const corpo = raiz.querySelector("[data-linhas]");
    const paginacao = raiz.querySelector("[data-paginacao]");
    const selects = [...raiz.querySelectorAll("[data-filtro]")];
    const acao = (nome) => raiz.querySelector(`[data-acao="${nome}"]`);

    let registros = [];
    let selecionado = null;
    let pagina = 1;

    preencherOpcoes(raiz);

    function atualizarOpcoesDosFiltros() {
        const dinamicas = config.opcoesDosFiltros?.(registros) ?? {};
        for (const [nome, pares] of Object.entries(dinamicas)) {
            const select = raiz.querySelector(`[data-filtro="${nome}"]`);
            const escolhido = select.value;
            select.length = 1; // mantém só a primeira opção, que é o nome do filtro
            preencherSelect(select, pares);
            select.value = pares.some(([valor]) => String(valor) === escolhido) ? escolhido : "";
        }
    }

    function selecionar(registro) {
        selecionado = registro;
        for (const linha of corpo.querySelectorAll(".tabela_linha")) {
            linha.setAttribute("aria-selected", String(registro !== null && linha.dataset.id === String(config.idDe(registro))));
        }
        const podeAlterar = registro !== null && (config.podeAlterar?.(registro) ?? true);
        acao("editar").disabled = !podeAlterar;
        acao("excluir").disabled = !podeAlterar;
    }

    function criarLinha(registro) {
        const alternar = () => selecionar(selecionado === registro ? null : registro);
        return criar("tr", {
            class: "tabela_linha",
            role: "row",
            tabindex: "0",
            "data-id": config.idDe(registro),
            "aria-selected": "false",
            onclick: alternar,
            onkeydown: (evento) => {
                if (evento.key !== "Enter" && evento.key !== " ") return;
                evento.preventDefault();
                alternar();
            },
        }, ...config.celulas(registro).map((conteudo) => criar("td", { role: "gridcell" }, conteudo)));
    }

    const linhaInteira = (classe, texto) =>
        criar("tr", { class: classe, role: "row" }, criar("td", { role: "gridcell" }, texto));

    function desenhar() {
        for (const select of selects) select.classList.toggle("filtro_ativo", select.value !== "");

        const visiveis = registros.filter((registro) =>
            selects.every((select) => !select.value || config.filtros[select.dataset.filtro](registro, select.value)));
        const totalPaginas = Math.max(1, Math.ceil(visiveis.length / LINHAS_POR_PAGINA));
        pagina = Math.min(pagina, totalPaginas);

        const linhas = [];
        let grupoAtual = null;
        for (const registro of visiveis.slice((pagina - 1) * LINHAS_POR_PAGINA, pagina * LINHAS_POR_PAGINA)) {
            const grupo = config.grupoDe?.(registro) ?? null;
            if (grupo !== grupoAtual) {
                linhas.push(linhaInteira("tabela_grupo", criar("strong", {}, grupo)));
                grupoAtual = grupo;
            }
            linhas.push(criarLinha(registro));
        }
        if (linhas.length === 0) {
            linhas.push(linhaInteira("tabela_vazia", registros.length
                ? "Nenhum registro corresponde aos filtros."
                : "Nenhum registro ainda."));
        }
        corpo.replaceChildren(...linhas);
        selecionar(null);

        desenharPaginacao(paginacao, {
            pagina,
            total: totalPaginas,
            aoMudar: (nova) => {
                pagina = nova;
                desenhar();
            },
        });
    }

    async function recarregar() {
        registros = await config.buscar();
        atualizarOpcoesDosFiltros();
        desenhar();
    }

    async function aoSalvar() {
        avisarDadosAlterados();
        try {
            await recarregar();
        } catch (falha) {
            corpo.replaceChildren(linhaInteira("tabela_vazia", falha.message));
        }
    }

    for (const select of selects) {
        select.addEventListener("change", () => {
            pagina = 1;
            desenhar();
        });
    }
    acao("novo").addEventListener("click", async () => {
        if (await config.abrirFormulario(null)) await aoSalvar();
    });
    acao("editar").addEventListener("click", async () => {
        if (await config.abrirFormulario(selecionado)) await aoSalvar();
    });
    acao("excluir").addEventListener("click", async () => {
        const registro = selecionado;
        const excluiu = await confirmarExclusao({
            titulo: "Excluir registro",
            mensagem: config.mensagemExclusao(registro),
            aoConfirmar: () => config.excluir(registro),
        });
        if (excluiu) await aoSalvar();
    });

    await recarregar();
}

// Mais recentes primeiro
export function porDataDecrescente(a, b) {
    return b.dataTransacao.localeCompare(a.dataTransacao) || b.idTransacao - a.idTransacao;
}
