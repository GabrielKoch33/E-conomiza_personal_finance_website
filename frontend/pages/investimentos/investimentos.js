import { listarAtivos } from "../../api/api.js";
import { clonarTemplate } from "../../utils/dom.js";
import { formatarDinheiro, formatarNumero } from "../../utils/formatadores.js";

// Ordem em que os grupos aparecem; grupo sem ativo não é mostrado
const grupos = [["ACAO", "Ações"], ["FII", "FIIs"], ["ETF", "ETFs"], ["CRIPTO", "Criptomoedas"]];

export async function iniciar(raiz) {
    const modeloGrupo = raiz.querySelector("#modelo_grupo");
    const modeloAtivo = raiz.querySelector("#modelo_ativo");
    const ativos = await listarAtivos();

    for (const [tipo, titulo] of grupos) {
        const doTipo = ativos.filter((ativo) => ativo.tipo === tipo);
        if (doTipo.length === 0) continue;

        const grupo = clonarTemplate(modeloGrupo, { titulo });
        grupo.querySelector(".grade_ativos").append(...doTipo.map((ativo) => clonarTemplate(modeloAtivo, {
            icone: ativo.ticker.slice(0, 4), // enquanto não há imagem do ativo
            ticker: ativo.ticker,
            quantidade: formatarNumero(ativo.quantidade),
            precoMedio: formatarDinheiro(ativo.precoMedio),
            total: formatarDinheiro(ativo.total),
        })));
        raiz.querySelector("#grupos_ativos").append(grupo);
    }
    raiz.querySelector("#ativos_vazio").hidden = ativos.length > 0;
}
