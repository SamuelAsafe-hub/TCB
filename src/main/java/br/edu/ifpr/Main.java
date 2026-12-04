
package br.edu.ifpr;

import java.sql.Date;
import java.sql.Time;
import java.util.Map;

import br.edu.ifpr.dao.AtividadeDAO;
import br.edu.ifpr.dao.UsuarioDAO;
import br.edu.ifpr.modelo.gest_Atividade.Atividade;
import br.edu.ifpr.modelo.gest_Usuario.Usuario;

import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class Main {

    public static void main(String[] args) {

        // Configuração do servidor
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public", Location.CLASSPATH);
        });

        // Rota de teste
        app.get("/api/teste", pedido -> pedido.result("API funcionando!"));

        // Cadastro de usuário
        app.post("/api/usuarios", pedido -> {

            Usuario usuario = pedido.bodyAsClass(Usuario.class);

            try {
                new UsuarioDAO().insUsuar(usuario);

                pedido.status(201).json(
                        Map.of("mensagem", "Usuário criado!"));

            } catch (Exception e) {
                e.printStackTrace();

                pedido.status(409).json(
                        Map.of("erro", "Nickname já existe ou dados inválidos"));
            }
        });

        // Login do usuário
        app.post("/api/login", pedido -> {

            Usuario usuario = pedido.bodyAsClass(Usuario.class);

            try {
                UsuarioDAO dao = new UsuarioDAO();

                int idUsuario = dao.buscarIdUsuario(
                        usuario.getNickname(),
                        usuario.getSenha());

                if (idUsuario != 0) {

                    pedido.req().getSession().setAttribute(
                            "id_Usuario", idUsuario);

                    pedido.status(200).json(
                            Map.of("mensagem", "Login realizado com sucesso!"));

                } else {
                    pedido.status(401).json(
                            Map.of("erro", "Nickname ou senha incorretos"));
                }

            } catch (Exception e) {
                e.printStackTrace();

                pedido.status(500).json(
                        Map.of("erro", "Erro ao realizar login"));
            }
        });

        // Verificar se o usuário está conectado
        app.get("/api/verificar-login", pedido -> {

            var sessao = pedido.req().getSession(false);

            if (sessao != null &&
                    sessao.getAttribute("id_Usuario") != null) {

                pedido.status(200).json(
                        Map.of("mensagem", "Usuário conectado"));

            } else {
                pedido.status(401).json(
                        Map.of("erro", "Usuário não conectado"));
            }
        });

        // Cadastro de atividade
        app.post("/api/atividades", pedido -> {

            var sessao = pedido.req().getSession(false);

            // Verificar sessão
            if (sessao == null ||
                    sessao.getAttribute("id_Usuario") == null) {

                pedido.status(401).json(
                        Map.of("erro", "Você precisa fazer login"));
                return;
            }

            try {

                int idUsuario = (Integer) sessao.getAttribute("id_Usuario");

                Map<String, Object> dados = pedido.bodyAsClass(Map.class);

                Atividade atividade = new Atividade();

                atividade.setId_Usuario(idUsuario);
                atividade.setDescricao((String) dados.get("descricao"));

                atividade.setData_Atividade(
                        Date.valueOf((String) dados.get("data_Atividade")));

                atividade.setHorario(
                        Time.valueOf((String) dados.get("horario") + ":00"));

                atividade.setDuracao(
                        Time.valueOf(String.valueOf(dados.get("duracao"))));

                new AtividadeDAO().inserirAtividade(atividade);

                pedido.status(201).json(
                        Map.of("mensagem", "Atividade registrada com sucesso!"));

            } catch (Exception e) {
                e.printStackTrace();

                pedido.status(500).json(
                        Map.of("erro", "Erro ao registrar atividade"));
            }
        });


        // Histórico de atividades do usuário
        app.get("/api/historicoAtividades", pedido -> {

            // Recupera a sessão existente
            var sessao = pedido.req().getSession(false);

            // Verifica se o usuário está conectado
            if (sessao == null ||
                    sessao.getAttribute("id_Usuario") == null) {

                pedido.status(401).json(
                        Map.of("erro", "Você precisa fazer login"));

                return;
            }

            try {

                // Recupera o ID do usuário conectado
                int idUsuario = (Integer) sessao.getAttribute("id_Usuario");

                // Consulta as atividades desse usuário no banco
                var atividades = new AtividadeDAO()
                        .listarAtividadesPorUsuario(idUsuario);

                // Retorna a lista de atividades em JSON
                pedido.status(200).json(atividades);

            } catch (Exception e) {

                e.printStackTrace();

                pedido.status(500).json(
                        Map.of("erro", "Erro ao consultar histórico"));
            }
        });

        // Iniciar servidor
        app.start(8081);
    }
}