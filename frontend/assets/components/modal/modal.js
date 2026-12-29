import { criar } from "../../../utils/dom.js";

let contador = 0;

// Enquanto a requisição está em andamento, Esc e clique fora não fecham o modal
const enviando = (dialogo) => dialogo.dataset.enviando === "sim";

function abrirDialogo(titulo, ...conteudo) {
    const idTitulo = `modal_titulo_${++contador}`;
    const dialogo = criar("dialog", { class: "modal", "aria-labelledby": idTitulo },
        criar("h2", { class: "modal_titulo", id: idTitulo }, titulo), ...conteudo);

    // Fecha ao clicar fora. Usa mousedown para não fechar quando o usuário
    // começa a selecionar um texto dentro do modal e solta o mouse fora.
    dialogo.addEventListener("mousedown", (evento) => {
        if (evento.target !== dialogo || enviando(dialogo)) return;
        const area = dialogo.getBoundingClientRect();
        const dentro = evento.clientX >= area.left && evento.clientX <= area.right
            && evento.clientY >= area.top && evento.clientY <= area.bottom;
        if (!dentro) dialogo.close();
    });
    dialogo.addEventListener("cancel", (evento) => {
        if (enviando(dialogo)) evento.preventDefault();
    });
    // Ao trocar de tela (ex.: botão voltar) o modal não pode ficar para trás
    const aoNavegar = () => dialogo.close();
    window.addEventListener("hashchange", aoNavegar);

    document.body.append(dialogo);
    dialogo.showModal();

    const fechado = new Promise((resolver) => {
        dialogo.addEventListener("close", () => {
            window.removeEventListener("hashchange", aoNavegar);
            dialogo.remove();
            resolver(dialogo.returnValue === "confirmado");
        });
    });
    return { dialogo, fechado };
}

// Executa a ação com o botão travado; se falhar, mostra a mensagem e mantém o modal aberto.
async function executar(dialogo, botao, erro, acao) {
    if (botao.disabled) return;
    botao.disabled = true;
    dialogo.dataset.enviando = "sim";
    erro.hidden = true;
    try {
        await acao();
        dialogo.close("confirmado");
    } catch (falha) {
        erro.textContent = falha.message;
        erro.hidden = false;
        botao.disabled = false;
        dialogo.dataset.enviando = "nao";
    }
}

// Abre um modal com o <form>. aoConfirmar recebe os dados { nomeDoCampo: valor }.
// Devolve uma Promise: true se foi salvo, false se o usuário fechou.
export function abrirFormulario({ titulo, formulario, aoConfirmar }) {
    const erro = criar("p", { class: "modal_erro", role: "alert", hidden: true });
    const botao = criar("button", { type: "submit", class: "botao botao_principal" }, "Confirmar");
    formulario.classList.add("modal_formulario");
    formulario.append(erro, criar("div", { class: "modal_acoes" }, botao));

    const { dialogo, fechado } = abrirDialogo(titulo, formulario);
    formulario.addEventListener("submit", (evento) => {
        evento.preventDefault();
        const dados = Object.fromEntries(new FormData(formulario));
        executar(dialogo, botao, erro, () => aoConfirmar(dados));
    });
    return fechado;
}

// Modal de confirmação para ações que não têm volta.
export function confirmarExclusao({ titulo, mensagem, aoConfirmar }) {
    const erro = criar("p", { class: "modal_erro", role: "alert", hidden: true });
    const cancelar = criar("button", { type: "button", class: "botao" }, "Cancelar");
    const excluir = criar("button", { type: "button", class: "botao botao_perigo" }, "Excluir");

    const { dialogo, fechado } = abrirDialogo(titulo,
        criar("p", { class: "modal_mensagem" }, mensagem),
        criar("div", { class: "modal_formulario" }, erro, criar("div", { class: "modal_acoes" }, cancelar, excluir)));
    cancelar.addEventListener("click", () => {
        if (!enviando(dialogo)) dialogo.close();
    });
    excluir.addEventListener("click", () => executar(dialogo, excluir, erro, aoConfirmar));
    return fechado;
}
