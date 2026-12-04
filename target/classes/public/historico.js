// Executa quando a página terminar de carregar
document.addEventListener("DOMContentLoaded", () => {
  // Local onde as atividades serão exibidas
  const listaAtividades = document.getElementById("listaAtividades");

  // Busca as atividades cadastradas pelo usuário
  fetch("/api/historicoAtividades")
    .then((resposta) => {
      // Verifica se o usuário está logado
      if (!resposta.ok) {
        throw new Error("Não foi possível carregar as atividades.");
      }

      // Converte a resposta para JSON
      return resposta.json();
    })
    .then((atividades) => {
      // Verifica se existem atividades cadastradas
      if (atividades.length === 0) {
        listaAtividades.innerHTML = "<p>Nenhuma atividade cadastrada.</p>";
        return;
      }

      // Percorre todas as atividades recebidas
      atividades.forEach((atividade) => {
        // Converte a data para o formato brasileiro
        const dataFormatada = new Date(
          atividade.data_Atividade,
        ).toLocaleDateString("pt-BR", {
          timeZone: "UTC",
        });

        // Cria um elemento para cada atividade
        const elemento = document.createElement("div");

        elemento.classList.add("atividade");

        // Insere as informações da atividade
        elemento.innerHTML = `
          <h3>${atividade.descricao}</h3>
          <p><strong>Data:</strong> ${dataFormatada}</p>
          <p><strong>Horário:</strong> ${atividade.horario}</p>
          <p><strong>Duração:</strong> ${atividade.duracao}</p>
        `;

        // Adiciona a atividade na página
        listaAtividades.appendChild(elemento);
      });
    })
    .catch((erro) => {
      // Exibe o erro no console
      console.error("Erro:", erro);

      listaAtividades.innerHTML =
        "<p>Erro ao carregar o histórico de atividades.</p>";
    });
});
