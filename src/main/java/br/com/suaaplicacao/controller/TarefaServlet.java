package br.com.suaaplicacao.controller;

import br.com.suaaplicacao.model.Tarefa;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet("/tarefa")
public class TarefaServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final List<Tarefa> bancoDeDadosSimulado = new ArrayList<>();
    private static final AtomicInteger geradorDeId = new AtomicInteger(1);

    @Override
    public void init() throws ServletException {
        bancoDeDadosSimulado.add(new Tarefa(geradorDeId.getAndIncrement(), "Estudar para a prova de A1"));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String descricao = request.getParameter("descricao");
        if (descricao != null && !descricao.trim().isEmpty()) {
            bancoDeDadosSimulado.add(new Tarefa(geradorDeId.getAndIncrement(), descricao));
        }
        response.sendRedirect("tarefa");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");
        if ("excluir".equals(acao)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                bancoDeDadosSimulado.removeIf(tarefa -> tarefa.getId() == id);
            } catch (NumberFormatException e) {
                // Lidar com erro se o ID não for um número
            }
            response.sendRedirect("tarefa");
        } else {
            request.setAttribute("listaDeTarefas", bancoDeDadosSimulado);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }
}