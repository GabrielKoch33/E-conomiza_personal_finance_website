import { criar } from "../../../utils/dom.js";

// Desenha « ‹ Página X de Y › » e chama aoMudar(novaPagina) a cada clique.
export function desenharPaginacao(container, { pagina, total, aoMudar }) {
    const botao = (simbolo, rotulo, destino, desabilitado) =>
        criar("button", {
            type: "button",
            class: "botao",
            "aria-label": rotulo,
            disabled: desabilitado,
            onclick: () => {
                aoMudar(destino);
                // Os botões foram redesenhados: devolve o foco para quem navega por teclado
                const novo = container.querySelector(`[aria-label="${rotulo}"]`);
                (novo.disabled ? container.querySelector("button:not(:disabled)") : novo)?.focus();
            },
        }, simbolo);

    container.replaceChildren(
        botao("«", "Primeira página", 1, pagina === 1),
        botao("‹", "Página anterior", pagina - 1, pagina === 1),
        criar("span", { "aria-live": "polite" }, `Página ${pagina} de ${total}`),
        botao("›", "Próxima página", pagina + 1, pagina === total),
        botao("»", "Última página", total, pagina === total),
    );
}
