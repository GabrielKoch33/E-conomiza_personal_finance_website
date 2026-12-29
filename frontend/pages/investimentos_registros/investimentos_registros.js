import * as api from "../../api/api.js";
import { abrirFormularioInvestimento } from "../../assets/components/formularios/formularios.js";
import { iniciarRegistros, porDataDecrescente } from "../../assets/components/registros/registros.js";
import { dentroDoPeriodo } from "../../utils/filtros.js";
import { formatarData, formatarDinheiro } from "../../utils/formatadores.js";
import { opcoes } from "../../utils/opcoes.js";

// Renda fixa é identificada pelo título; renda variável e cripto, pelo ticker
const ativoDe = (registro) => registro.ticker ?? registro.nomeTitulo;

export async function iniciar(raiz) {
    await iniciarRegistros(raiz, {
        buscar: async () => (await api.listarInvestimentos()).sort(porDataDecrescente),
        idDe: (registro) => registro.idTransacao,
        celulas: (registro) => [
            formatarData(registro.dataTransacao),
            ativoDe(registro),
            opcoes.siglaInvestimento[registro.tipoInvestimento],
            opcoes.operacaoInvestimento[registro.tipoOperacao],
            formatarDinheiro(registro.valorTransacao),
        ],
        filtros: {
            periodo: (registro, periodo) => dentroDoPeriodo(registro.dataTransacao, periodo),
            classe: (registro, classe) => registro.tipoInvestimento === classe,
            ativo: (registro, ativo) => ativoDe(registro) === ativo,
        },
        opcoesDosFiltros: (registros) => ({
            ativo: [...new Set(registros.map(ativoDe))].sort().map((ativo) => [ativo, ativo]),
        }),
        abrirFormulario: abrirFormularioInvestimento,
        excluir: (registro) => api.excluirInvestimento(registro.tipoInvestimento, registro.idTransacao),
        mensagemExclusao: (registro) =>
            `O registro de ${ativoDe(registro)} no valor de ${formatarDinheiro(registro.valorTransacao)} será excluído. Esta ação não pode ser desfeita.`,
    });
}
