import { listarCofrinhos } from "../../api/api.js";
import { abrirFormularioCofrinho } from "../../assets/components/formularios/formularios.js";
import { avisarDadosAlterados } from "../../assets/components/registros/registros.js";
import { clonarTemplate } from "../../utils/dom.js";
import { formatarData, formatarDinheiro } from "../../utils/formatadores.js";

const temMeta = (cofrinho) => cofrinho.valorAlvo > 0;
const porcentagem = (parte, total) => (total > 0 ? Math.round((parte / total) * 100) : 0);

export async function iniciar(raiz) {
    const modelo = raiz.querySelector("#modelo_cofrinho");

    function criarCartao(cofrinho, totalGuardado) {
        // Com meta, o nível é o progresso dela. Sem meta, é a fatia deste cofrinho
        // no total guardado.
        const nivel = porcentagem(cofrinho.valorAtual, temMeta(cofrinho) ? cofrinho.valorAlvo : totalGuardado);
        const cartao = clonarTemplate(modelo, {
            nome: cofrinho.nome,
            dataCriacao: formatarData(cofrinho.dataCriacao),
            valorAtual: formatarDinheiro(cofrinho.valorAtual),
            detalhe: temMeta(cofrinho)
                ? `Meta: ${formatarDinheiro(cofrinho.valorAlvo)} (${nivel}%)`
                : cofrinho.descricao,
        });

        const rotulo = `${nivel}% ${temMeta(cofrinho) ? "da meta" : "do total guardado em cofrinhos"}`;
        const barra = cartao.querySelector(".cofrinho_nivel");
        barra.setAttribute("aria-label", rotulo);
        barra.title = rotulo;
        cartao.querySelector(".cofrinho_preenchido").style.height = `${Math.min(Math.max(nivel, 0), 100)}%`;

        cartao.querySelector("button").addEventListener("click", async () => {
            if (!await abrirFormularioCofrinho(null, cofrinho.id)) return;
            avisarDadosAlterados();
            await desenhar();
        });
        return cartao;
    }

    async function desenhar() {
        const cofrinhos = await listarCofrinhos();
        const total = cofrinhos.reduce((soma, cofrinho) => soma + cofrinho.valorAtual, 0);
        const semMeta = cofrinhos.filter((cofrinho) => !temMeta(cofrinho));
        const cartoes = (lista) => lista.map((cofrinho) => criarCartao(cofrinho, total));

        raiz.querySelector("#cofrinhos_com_meta").replaceChildren(...cartoes(cofrinhos.filter(temMeta)));
        raiz.querySelector("#cofrinhos_sem_meta").replaceChildren(...cartoes(semMeta));
        raiz.querySelector("#divisor_sem_meta").hidden = semMeta.length === 0;
        raiz.querySelector("#cofrinhos_vazio").hidden = cofrinhos.length > 0;
    }

    await desenhar();
}
