document.getElementById("btnEntrar").addEventListener("click", async () => {
  // Montar objeto
  const usuario = {
    nickname: document.getElementById("nickname").value,
    senha: document.getElementById("senha").value,
  };

  // Navegador chama rota do Java
  const resp = await fetch("/api/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(usuario),
  });

  const dados = await resp.json();
  const msg = document.getElementById("mensagem");

  if (resp.ok) {
    msg.textContent = dados.mensagem;

    // Ir para outra página
    window.location.href = "/atividades.html";
  } else {
    msg.textContent = "Erro: " + dados.erro;
  }
});
