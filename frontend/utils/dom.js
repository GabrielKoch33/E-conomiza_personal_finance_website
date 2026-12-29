// Pequenos atalhos para montar elementos. Textos entram sempre como texto,
// nunca como HTML, então dados do usuário não conseguem injetar código na página.

export function criar(tag, atributos = {}, ...filhos) {
    const elemento = document.createElement(tag);
    for (const [nome, valor] of Object.entries(atributos)) {
        if (valor === null || valor === undefined || valor === false) continue;
        if (nome.startsWith("on")) elemento.addEventListener(nome.slice(2), valor);
        else elemento.setAttribute(nome, valor === true ? "" : valor);
    }
    elemento.append(...filhos);
    return elemento;
}

// Clona um <template> e preenche cada [data-campo="x"] com valores.x
export function clonarTemplate(template, valores) {
    const elemento = template.content.firstElementChild.cloneNode(true);
    for (const campo of elemento.querySelectorAll("[data-campo]")) {
        campo.textContent = valores[campo.dataset.campo] ?? "";
    }
    return elemento;
}

export async function carregarHtml(url) {
    const resposta = await fetch(url);
    if (!resposta.ok) throw new Error(`Não foi possível carregar ${url}`);
    return resposta.text();
}
