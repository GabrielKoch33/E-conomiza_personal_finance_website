// Os quatro formulários do sistema. O HTML de cada um está no arquivo ao lado;
// aqui eles são preenchidos, lidos e convertidos para o formato dos RequestDTOs.
import * as api from "../../../api/api.js";
import { carregarHtml } from "../../../utils/dom.js";
import { formatarDinheiro, paraDataIso, paraLocalDateTime } from "../../../utils/formatadores.js";
import { preencherOpcoes, preencherSelect } from "../../../utils/opcoes.js";
import { ativarCampoDinheiro, lerDinheiro } from "../campos/campo_dinheiro.js";
import { abrirFormulario } from "../modal/modal.js";

async function montarFormulario(nome) {
    const formulario = document.createElement("form");
    formulario.innerHTML = await carregarHtml(`/assets/components/formularios/${nome}.html`);
    preencherOpcoes(formulario);

    const campoValor = formulario.elements.valorTransacao;
    if (campoValor) ativarCampoDinheiro(campoValor);

    // Regra do README: não há movimentação com data futura
    const campoData = formulario.elements.dataTransacao;
    if (campoData) {
        campoData.max = paraDataIso(new Date());
        campoData.value = campoData.max;
    }
    return formulario;
}

// Coloca os valores de um registro existente nos campos de mesmo nome
function preencherCampos(formulario, registro) {
    for (const [nome, valor] of Object.entries(registro)) {
        const campo = formulario.elements[nome];
        if (!campo || valor === null || valor === undefined) continue;
        if (nome === "valorTransacao") campo.value = formatarDinheiro(valor);
        else if (nome.startsWith("data")) campo.value = valor.slice(0, 10);
        else campo.value = valor;
    }
}

function lerValorPositivo(texto) {
    const valor = lerDinheiro(texto);
    if (valor <= 0) throw new Error("Informe um valor maior que zero.");
    return valor;
}

// Campos presentes em toda transação
const lerTransacao = (dados) => ({
    tipoOperacao: dados.tipoOperacao,
    dataTransacao: paraLocalDateTime(dados.dataTransacao),
    valorTransacao: lerValorPositivo(dados.valorTransacao),
});

export async function abrirFormularioMovimentacao(registro) {
    const [formulario, categorias] = await Promise.all([montarFormulario("movimentacao"), api.listarCategorias()]);
    preencherSelect(formulario.elements.idCategoria, categorias.map(({ id, nome }) => [id, nome]));
    if (registro) preencherCampos(formulario, registro);

    return abrirFormulario({
        titulo: registro ? "Editar transação" : "Nova transação",
        formulario,
        aoConfirmar: (dados) => {
            const dto = {
                ...lerTransacao(dados),
                descricao: dados.descricao.trim(),
                idCategoria: Number(dados.idCategoria),
                meioDePagamento: dados.meioDePagamento,
            };
            return registro ? api.atualizarMovimentacao(registro.idTransacao, dto) : api.criarMovimentacao(dto);
        },
    });
}

export async function abrirFormularioCategoria(registro) {
    const formulario = await montarFormulario("categoria");
    if (registro) preencherCampos(formulario, registro);

    return abrirFormulario({
        titulo: registro ? "Editar categoria" : "Nova categoria",
        formulario,
        aoConfirmar: (dados) => {
            const dto = { nome: dados.nome.trim(), tipo: dados.tipo };
            if (!dto.nome) throw new Error("Informe o nome da categoria.");
            return registro ? api.atualizarCategoria(registro.id, dto) : api.criarCategoria(dto);
        },
    });
}

// idCofrinho: já deixa o cofrinho escolhido (botão "Guardar dinheiro")
export async function abrirFormularioCofrinho(registro, idCofrinho = null) {
    const [formulario, cofrinhos] = await Promise.all([montarFormulario("cofrinho"), api.listarCofrinhos()]);
    preencherSelect(formulario.elements.idCofrinho, cofrinhos.map(({ id, nome }) => [id, nome]));
    if (idCofrinho !== null) formulario.elements.idCofrinho.value = idCofrinho;
    if (registro) preencherCampos(formulario, registro);

    let titulo = registro ? "Editar registro" : "Novo registro";
    if (idCofrinho !== null) titulo = "Guardar dinheiro";
    return abrirFormulario({
        titulo,
        formulario,
        aoConfirmar: (dados) => {
            const dto = {
                ...lerTransacao(dados),
                descricao: dados.descricao.trim(),
                idCofrinho: Number(dados.idCofrinho),
            };
            return registro ? api.atualizarTransacaoCofrinho(registro.idTransacao, dto) : api.criarTransacaoCofrinho(dto);
        },
    });
}

// Campos específicos de cada classe -> parte final do RequestDTO correspondente
const lerClasse = {
    RENDA_FIXA: (dados) => ({
        tipoRendaFixa: dados.tipoRendaFixa,
        nomeTitulo: dados.nomeTitulo.trim(),
        indexador: dados.indexador,
        taxa: Number(dados.taxa),
        dataVencimento: paraLocalDateTime(dados.dataVencimento),
    }),
    RENDA_VARIAVEL: (dados) => ({
        tipoRendaVariavel: dados.tipoRendaVariavel,
        ticker: dados.ticker.trim().toUpperCase(),
        quantidadeComprada: Number(dados.quantidadeComprada),
    }),
    CRIPTO: (dados) => ({
        ticker: dados.ticker.trim().toUpperCase(),
        quantidade: Number(dados.quantidade),
    }),
};

export async function abrirFormularioInvestimento(registro) {
    const formulario = await montarFormulario("investimento");
    const classe = formulario.elements.tipoInvestimento;

    // Campo dentro de fieldset desabilitado não é validado nem enviado
    const mostrarClasse = () => {
        for (const grupo of formulario.querySelectorAll("[data-classe]")) {
            grupo.hidden = grupo.dataset.classe !== classe.value;
            grupo.disabled = grupo.hidden;
        }
    };
    classe.addEventListener("change", mostrarClasse);

    if (registro) {
        classe.value = registro.tipoInvestimento;
        classe.disabled = true; // cada classe é uma tabela diferente no banco
        const grupo = formulario.querySelector(`[data-classe="${classe.value}"]`);
        preencherCampos(formulario, {
            tipoOperacao: registro.tipoOperacao,
            valorTransacao: registro.valorTransacao,
            dataTransacao: registro.dataTransacao,
        });
        preencherCampos(grupo, registro);
    }
    mostrarClasse();

    return abrirFormulario({
        titulo: registro ? "Editar registro" : "Novo registro",
        formulario,
        aoConfirmar: (dados) => {
            const tipo = classe.value;
            const dto = { ...lerTransacao(dados), ...lerClasse[tipo](dados) };
            return registro
                ? api.atualizarInvestimento(tipo, registro.idTransacao, dto)
                : api.criarInvestimento(tipo, dto);
        },
    });
}
