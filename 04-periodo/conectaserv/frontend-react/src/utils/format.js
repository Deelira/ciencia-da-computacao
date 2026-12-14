export function formatarPreco(valor) {
  return new Intl.NumberFormat("pt-BR", {
    style: "currency",
    currency: "BRL",
  }).format(Number(valor) || 0);
}

export function formatarData(iso) {
  if (!iso) return "";
  const [ano, mes, dia] = String(iso).slice(0, 10).split("-");
  return `${dia}/${mes}/${ano}`;
}

export const STATUS_LABEL = {
  pendente: "Pendente",
  aceito: "Aceito",
  recusado: "Recusado",
  concluido: "Concluído",
  cancelado: "Cancelado",
};
