async function verificarLogin() {
  try {
    const resp = await fetch("/api/verificar-login");

    if (!resp.ok) {
      window.location.href = "/login.html";
    }
  } catch (erro) {
    console.error("Erro ao verificar login:", erro);
  }
}

verificarLogin();
