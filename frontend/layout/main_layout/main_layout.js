// Camada externa do sistema: menu, topo e troca de páginas (SPA) pelo hash da URL.
import { buscarResumo, buscarUsuario } from "../../api/api.js";
import { EVENTO_DADOS_ALTERADOS } from "../../assets/components/registros/registros.js";
import { carregarHtml, criar } from "../../utils/dom.js";
import { formatarDinheiro } from "../../utils/formatadores.js";

// Para criar uma página: pages/<pagina>/<pagina>.html, .scss e .js + uma linha aqui.
// O .js da página exporta iniciar(raiz), chamada depois que o HTML entra na tela.
const ROTA_INICIAL = "#/dashboards";
const rotas = {
    "#/dashboards": { titulo: "Dashboards", pagina: "dashboards" },
    "#/movimentacoes/registros": { titulo: "Movimentações", pagina: "movimentacoes" },
    "#/movimentacoes/categorias": { titulo: "Categorias", pagina: "movimentacoes_categorias" },
    "#/cofrinhos/metas": { titulo: "Cofrinhos", pagina: "cofrinhos" },
    "#/cofrinhos/registros": { titulo: "Cofrinhos", pagina: "cofrinhos_registros" },
    "#/investimentos/ativos": { titulo: "Investimentos", pagina: "investimentos" },
    "#/investimentos/registros": { titulo: "Investimentos", pagina: "investimentos_registros" },
    "#/relatorios": { titulo: "Relatórios", pagina: "relatorios" },
};

const conteudo = document.querySelector("#conteudo");
const estilosCarregados = new Map();
let navegacaoAtual = 0;

function carregarEstilo(url) {
    if (!estilosCarregados.has(url)) {
        estilosCarregados.set(url, new Promise((resolver) => {
            const link = criar("link", { rel: "stylesheet", href: url, onload: resolver, onerror: resolver });
            document.head.append(link);
        }));
    }
    return estilosCarregados.get(url);
}

function marcarMenu(rota) {
    const modulo = rota.split("/")[1];
    for (const item of document.querySelectorAll("[data-modulo]")) {
        const ativo = item.dataset.modulo === modulo;
        item.classList.toggle("modulo_ativo", ativo);
        const submenu = item.querySelector(".submenu");
        if (submenu) submenu.hidden = !ativo;
    }
    for (const link of document.querySelectorAll(".menu a")) {
        if (link.getAttribute("href") === rota) link.setAttribute("aria-current", "page");
        else link.removeAttribute("aria-current");
    }
}

async function navegar() {
    const rota = location.hash;
    if (!rotas[rota]) {
        location.replace(ROTA_INICIAL);
        return;
    }
    const { titulo, pagina } = rotas[rota];
    const navegacao = ++navegacaoAtual;

    marcarMenu(rota);
    document.querySelector("#titulo_modulo").textContent = titulo;
    document.title = `${titulo} | E-conomiza`;

    const raiz = criar("div", { class: `pagina pagina_${pagina}` });
    try {
        const base = `/pages/${pagina}/${pagina}`;
        const [html, modulo] = await Promise.all([
            carregarHtml(`${base}.html`),
            import(`${base}.js`),
            carregarEstilo(`${base}.css`),
        ]);
        // O usuário já foi para outra página enquanto esta carregava
        if (navegacao !== navegacaoAtual) return;
        raiz.innerHTML = html;
        conteudo.replaceChildren(raiz);
        conteudo.scrollTop = 0;
        await modulo.iniciar(raiz);
    } catch (falha) {
        console.error(falha);
        if (navegacao !== navegacaoAtual) return;
        conteudo.replaceChildren(criar("p", { class: "aviso_erro", role: "alert" },
            `Não foi possível carregar esta página. ${falha.message}`));
    }
}

async function atualizarResumo() {
    try {
        const resumo = await buscarResumo();
        for (const campo of document.querySelectorAll("[data-resumo]")) {
            campo.textContent = formatarDinheiro(resumo[campo.dataset.resumo]);
        }
    } catch (falha) {
        console.error(falha);
        for (const campo of document.querySelectorAll("[data-resumo]")) campo.textContent = "—";
    }
}

async function mostrarUsuario() {
    try {
        document.querySelector("#nome_usuario").textContent = (await buscarUsuario()).nome;
    } catch (falha) {
        console.error(falha);
    }
}

window.addEventListener("hashchange", navegar);
document.addEventListener(EVENTO_DADOS_ALTERADOS, atualizarResumo);
navegar();
atualizarResumo();
mostrarUsuario();
