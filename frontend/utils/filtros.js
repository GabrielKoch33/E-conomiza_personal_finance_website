// Regras dos filtros que se repetem entre as telas de registros.
import { paraDataIso } from "./formatadores.js";

export function dentroDoPeriodo(dataIso, periodo) {
    const hoje = new Date();
    const ano = hoje.getFullYear();
    const mes = hoje.getMonth();
    const intervalos = {
        MES_ATUAL: [new Date(ano, mes, 1), new Date(ano, mes + 1, 0)],
        MES_PASSADO: [new Date(ano, mes - 1, 1), new Date(ano, mes, 0)],
        ULTIMOS_3_MESES: [new Date(ano, mes - 2, 1), new Date(ano, mes + 1, 0)],
        ANO_ATUAL: [new Date(ano, 0, 1), new Date(ano, 11, 31)],
    };
    const [inicio, fim] = intervalos[periodo].map(paraDataIso);
    const data = dataIso.slice(0, 10);
    return data >= inicio && data <= fim;
}

// faixa: "100-500" ou "1000-" (sem limite superior)
export function dentroDaFaixa(valor, faixa) {
    const [minimo, maximo] = faixa.split("-");
    return valor >= Number(minimo) && (maximo === "" || valor <= Number(maximo));
}
