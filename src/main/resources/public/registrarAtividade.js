document
  .getElementById("formAtividade")
  .addEventListener("submit", async (evento) => {
    evento.preventDefault();

    const msg = document.getElementById("mensagem");

    const atividade = {
      descricao: document.getElementById("descricao").value,
      data_Atividade: document.getElementById("data").value,
      horario: document.getElementById("horario").value,
      duracao: document.getElementById("duracao").value,
    };

    try {
      const resp = await fetch("/api/atividades", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(atividade),
      });

      const dados = await resp.json();

      if (resp.ok) {
        msg.textContent = dados.mensagem;

        document.getElementById("formAtividade").reset();
      } else {
        msg.textContent = "Erro: " + dados.erro;
      }
    } catch (erro) {
      msg.textContent = "Não foi possível conectar ao servidor.";
      console.error(erro);
    }
  });
