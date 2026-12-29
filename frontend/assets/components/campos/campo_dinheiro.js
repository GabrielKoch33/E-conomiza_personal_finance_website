import { formatarDinheiro } from "../../../utils/formatadores.js";

// Máscara de dinheiro: o usuário digita só números e eles entram pelos centavos.
// "1", "12", "123" -> R$ 0,01, R$ 0,12, R$ 1,23
export function ativarCampoDinheiro(input) {
    input.addEventListener("input", () => {
        const centavos = Number(input.value.replace(/\D/g, "").slice(0, 13));
        input.value = centavos ? formatarDinheiro(centavos / 100) : "";
    });
}

export function lerDinheiro(texto) {
    return Number(String(texto).replace(/\D/g, "")) / 100;
}
