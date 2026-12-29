import * as api from "../../api/api.js";
import { abrirFormularioCofrinho } from "../../assets/components/formularios/formularios.js";
import { iniciarRegistros, porDataDecrescente } from "../../assets/components/registros/registros.js";
import { dentroDoPeriodo } from "../../utils/filtros.js";
import { formatarData, formatarDinheiro } from "../../utils/formatadores.js";
import { opcoes } from "../../utils/opcoes.js";

export async function iniciar(raiz) {
    let cofrinhos = [];
    const nomeDoCofrinho = (id) => cofrinhos.find((cofrinho) => cofrinho.id === id)?.nome ?? "—";

    await iniciarRegistros(raiz, {
        buscar: async () => {
            const [transacoes, listaCofrinhos] = await Promise.all([api.listarTransacoesCofrinho(), api.listarCofrinhos()]);
            cofrinhos = listaCofrinhos;
            return transacoes.sort(porDataDecrescente);
        },
        idDe: (registro) => registro.idTransacao,
        celulas: (registro) => [
            formatarData(registro.dataTransacao),
            registro.descricao || "—",
            nomeDoCofrinho(registro.idCofrinho),
            opcoes.operacaoCofrinho[registro.tipoOperacao],
            formatarDinheiro(registro.valorTransacao),
        ],
        filtros: {
            periodo: (registro, periodo) => dentroDoPeriodo(registro.dataTransacao, periodo),
            cofrinho: (registro, id) => String(registro.idCofrinho) === id,
            operacao: (registro, operacao) => registro.tipoOperacao === operacao,
        },
        opcoesDosFiltros: () => ({ cofrinho: cofrinhos.map(({ id, nome }) => [id, nome]) }),
        abrirFormulario: abrirFormularioCofrinho,
        excluir: (registro) => api.excluirTransacaoCofrinho(registro.idTransacao),
        mensagemExclusao: (registro) =>
            `O registro de ${formatarDinheiro(registro.valorTransacao)} em "${nomeDoCofrinho(registro.idCofrinho)}" será excluído. Esta ação não pode ser desfeita.`,
    });
}
