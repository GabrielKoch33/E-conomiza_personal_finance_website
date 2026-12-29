// Gráficos feitos só com HTML, CSS e SVG.
import { criar } from "../../../utils/dom.js";
import { formatarCompacto, formatarDinheiro } from "../../../utils/formatadores.js";

const SVG = "http://www.w3.org/2000/svg";

function criarSvg(tag, atributos) {
    const elemento = document.createElementNS(SVG, tag);
    for (const [nome, valor] of Object.entries(atributos)) elemento.setAttribute(nome, valor);
    return elemento;
}

// "2026-12" -> "dez"
function nomeDoMes(mes) {
    const [ano, numero] = mes.split("-").map(Number);
    return new Date(ano, numero - 1, 1).toLocaleDateString("pt-BR", { month: "short" }).replace(".", "");
}

// Escolhe limites "redondos" para o eixo Y, sempre incluindo o zero.
function calcularEscala(valores) {
    const maior = Math.max(...valores, 0);
    const menor = Math.min(...valores, 0);
    const bruto = (maior - menor) / 4 || 1;
    const potencia = 10 ** Math.floor(Math.log10(bruto));
    const passo = [1, 2, 2.5, 5, 10].map((fator) => fator * potencia).find((candidato) => candidato >= bruto);
    const minimo = Math.floor(menor / passo) * passo;
    const maximo = Math.max(Math.ceil(maior / passo) * passo, minimo + passo);

    const marcas = [];
    for (let i = 0; minimo + i * passo <= maximo + passo / 2; i++) marcas.push(minimo + i * passo);
    return { marcas, posicao: (valor) => ((valor - minimo) / (maximo - minimo)) * 100 };
}

function ligarDica(elemento, linhas) {
    let dica = null;
    const mostrar = (x, y) => {
        dica ??= criar("div", { class: "grafico_dica" }, ...linhas.map((linha) => criar("span", {}, linha)));
        if (!dica.isConnected) elemento.closest(".cartao").append(dica);
        const { width, height } = dica.getBoundingClientRect();
        dica.style.left = `${Math.min(x + 14, innerWidth - width - 8)}px`;
        dica.style.top = `${Math.max(y - height - 10, 8)}px`;
    };
    const esconder = () => dica?.remove();
    elemento.addEventListener("pointermove", (evento) => mostrar(evento.clientX, evento.clientY));
    elemento.addEventListener("pointerleave", esconder);
    elemento.addEventListener("focus", () => {
        if (!elemento.matches(":focus-visible")) return;
        const area = elemento.getBoundingClientRect();
        mostrar(area.left + area.width / 2, area.top + area.height / 2);
    });
    elemento.addEventListener("blur", esconder);
}

function mostrarVazio(container) {
    container.replaceChildren(criar("p", { class: "grafico_vazio" }, "Sem dados no período."));
}

// Monta os eixos e uma faixa por mês; quem chama desenha o conteúdo de cada faixa.
function montarEixos(container, meses, escala, criarConteudo, textosDaDica) {
    const eixoY = criar("div", { class: "grafico_eixo_y", "aria-hidden": "true" });
    const area = criar("div", { class: "grafico_area" });
    for (const marca of escala.marcas) {
        const altura = `bottom: ${escala.posicao(marca)}%`;
        eixoY.append(criar("span", { style: altura }, formatarCompacto(marca)));
        area.append(criar("div", { class: "grafico_guia", style: altura }));
    }
    meses.forEach((mes, indice) => {
        const linhas = [nomeDoMes(mes), ...textosDaDica(indice)];
        const faixa = criar("div", {
            class: "grafico_mes", tabindex: "0", role: "img", "aria-label": linhas.join(", "),
        }, ...criarConteudo(indice));
        ligarDica(faixa, linhas);
        area.append(faixa);
    });
    const eixoX = criar("div", { class: "grafico_eixo_x", "aria-hidden": "true" },
        ...meses.map((mes) => criar("span", {}, nomeDoMes(mes))));
    container.replaceChildren(criar("div", { class: "grafico" }, eixoY, area, eixoX));
    return area;
}

// pontos: [{ mes, valor }]
export function desenharLinha(container, pontos) {
    if (pontos.length === 0) return mostrarVazio(container);
    const escala = calcularEscala(pontos.map((ponto) => ponto.valor));
    const area = montarEixos(container, pontos.map((ponto) => ponto.mes), escala,
        (i) => [criar("span", { class: "grafico_ponto", style: `bottom: ${escala.posicao(pontos[i].valor)}%` })],
        (i) => [formatarDinheiro(pontos[i].valor)]);

    const coordenadas = pontos.map((ponto, i) =>
        `${((i + 0.5) / pontos.length) * 100},${100 - escala.posicao(ponto.valor)}`);
    const svg = criarSvg("svg", {
        class: "grafico_linha", viewBox: "0 0 100 100", preserveAspectRatio: "none", "aria-hidden": "true",
    });
    svg.append(criarSvg("polyline", { points: coordenadas.join(" ") }));
    area.querySelector(".grafico_mes").before(svg);
}

// series: [{ rotulo, classe, valores: [número por mês] }]
export function desenharBarras(container, meses, series) {
    if (meses.length === 0) return mostrarVazio(container);
    const escala = calcularEscala(series.flatMap((serie) => serie.valores));
    montarEixos(container, meses, escala,
        (i) => series.map((serie) => criar("span", {
            class: `grafico_barra ${serie.classe}`, style: `height: ${escala.posicao(serie.valores[i])}%`,
        })),
        (i) => series.map((serie) => `${serie.rotulo}: ${formatarDinheiro(serie.valores[i])}`));
}

const CORES_ROSCA = ["serie_verde", "serie_laranja", "serie_menta", "serie_escura"];

// fatias: [{ rotulo, valor }]. Mostra as 3 maiores e soma o restante em "Outras".
export function desenharRosca(container, fatias) {
    const ordenadas = fatias.filter((fatia) => fatia.valor > 0).sort((a, b) => b.valor - a.valor);
    const total = ordenadas.reduce((soma, fatia) => soma + fatia.valor, 0);
    if (total === 0) return mostrarVazio(container);

    const limite = CORES_ROSCA.length;
    const visiveis = ordenadas.length <= limite ? ordenadas : [
        ...ordenadas.slice(0, limite - 1),
        { rotulo: "Outras", valor: ordenadas.slice(limite - 1).reduce((soma, fatia) => soma + fatia.valor, 0) },
    ];

    const svg = criarSvg("svg", { class: "grafico_rosca", viewBox: "0 0 320 320", "aria-hidden": "true" });
    const legenda = criar("ul", { class: "grafico_legenda" });
    let inicio = 0;
    visiveis.forEach(({ rotulo, valor }, i) => {
        const parte = (valor / total) * 100;
        const arco = criarSvg("circle", {
            class: CORES_ROSCA[i], cx: 160, cy: 160, r: 128, pathLength: 100,
            "stroke-dasharray": `${parte} ${100 - parte}`, "stroke-dashoffset": -inicio,
        });
        ligarDica(arco, [rotulo, formatarDinheiro(valor)]);
        svg.append(arco);
        inicio += parte;
        legenda.append(criar("li", {},
            criar("span", { class: `grafico_amostra ${CORES_ROSCA[i]}` }), rotulo, criar("span", {}, `${Math.round(parte)}%`)));
    });
    container.replaceChildren(svg, legenda);
}
