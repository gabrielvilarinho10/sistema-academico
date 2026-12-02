<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Sistema Acadêmico</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>
<header>
    <h1><a href="${pageContext.request.contextPath}/">Sistema Acadêmico</a></h1>
    <jsp:include page="/WEB-INF/views/menu.jsp" />
</header>
<main>
    <h2>Projeto evolutivo com Servlets</h2>
    <p>Aplicação didática para a disciplina Programação para Web I.</p>
    <nav>
        <a class="btn" href="${pageContext.request.contextPath}/alunos">Gerenciar alunos</a>
        <a class="btn" href="${pageContext.request.contextPath}/alunos?acao=novo">Novo aluno</a>
    </nav>
</main>
<footer>Programação para Web I</footer>
</body>
</html>
