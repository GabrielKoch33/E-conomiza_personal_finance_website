// Conversões entre o formato da API (número, LocalDateTime) e o que aparece na tela.

const formatoDinheiro = new Intl.NumberFormat("pt-BR", { style: "currency", currency: "BRL" });
const formatoCompacto = new Intl.NumberFormat("pt-BR", { notation: "compact", maximumFractionDigits: 1 });
const formatoNumero = new Intl.NumberFormat("pt-BR", { maximumFractionDigits: 8 });

export function formatarDinheiro(valor) {
    return formatoDinheiro.format(valor ?? 0);
}

// Usado nos eixos dos gráficos: 4500 -> "4,5 mil"
export function formatarCompacto(valor) {
    return formatoCompacto.format(valor);
}

export function formatarNumero(valor) {
    return formatoNumero.format(valor);
}

// "2026-12-29T00:00:00" -> "29/12/2026"
export function formatarData(dataIso) {
    if (!dataIso) return "—";
    return dataIso.slice(0, 10).split("-").reverse().join("/");
}

// Date -> "2026-12-29", no fuso local (toISOString usaria UTC e poderia trocar o dia)
export function paraDataIso(data) {
    const mes = String(data.getMonth() + 1).padStart(2, "0");
    const dia = String(data.getDate()).padStart(2, "0");
    return `${data.getFullYear()}-${mes}-${dia}`;
}

// "2026-12-29" (input date) -> "2026-12-29T00:00:00" (LocalDateTime)
export function paraLocalDateTime(dataIso) {
    return `${dataIso}T00:00:00`;
}
