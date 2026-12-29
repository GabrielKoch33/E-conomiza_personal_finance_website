import { buscarDashboard } from "../../api/api.js";
import { desenharBarras, desenharLinha, desenharRosca } from "../../assets/components/grafico/grafico.js";

export async function iniciar(raiz) {
    const { evolucaoSaldo, entradasSaidas, gastosPorCategoria } = await buscarDashboard();

    desenharLinha(raiz.querySelector("#grafico_saldo"),
        evolucaoSaldo.map(({ mes, saldo }) => ({ mes, valor: saldo })));

    desenharBarras(raiz.querySelector("#grafico_movimento"), entradasSaidas.map(({ mes }) => mes), [
        { rotulo: "Entradas", classe: "serie_verde", valores: entradasSaidas.map(({ entradas }) => entradas) },
        { rotulo: "Saídas", classe: "serie_laranja", valores: entradasSaidas.map(({ saidas }) => saidas) },
    ]);

    desenharRosca(raiz.querySelector("#grafico_categorias"),
        gastosPorCategoria.map(({ categoria, valor }) => ({ rotulo: categoria, valor })));
}
