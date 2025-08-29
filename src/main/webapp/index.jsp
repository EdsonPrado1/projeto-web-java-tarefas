<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gerenciador de Tarefas</title>
<style>
    body { font-family: Arial, sans-serif; margin: 40px; }
    .container { max-width: 600px; margin: auto; }
</style>
</head>
<body>
<div class="container">
    <h2>Nova Tarefa</h2>
    <form action="tarefa" method="post">
        <input type="text" name="descricao" placeholder="Digite a descrição da tarefa" required size="50">
        <button type="submit">Cadastrar</button>
    </form>
    <hr style="margin-top: 30px;">
    <h2>Lista de Tarefas</h2>
    <table border="1" width="100%">
        <thead>
            <tr>
                <th>Descrição</th>
                <th>Ação</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="tarefa" items="${listaDeTarefas}">
                <tr>
                    <td>${tarefa.descricao}</td>
                    <td><a href="tarefa?acao=excluir&id=${tarefa.id}">Excluir</a></td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>