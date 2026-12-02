<%@ page pageEncoding="UTF-8" session="false" %>
<%
    // Menu de navegação compartilhado, incluído no cabeçalho de todas as páginas.
    HttpSession sessaoAtual = request.getSession(false);
    String usuarioLogado = sessaoAtual == null ? null : (String) sessaoAtual.getAttribute("usuarioLogado");
%>
<nav class="menu">
    <a href="${pageContext.request.contextPath}/">Início</a>
    <a href="${pageContext.request.contextPath}/alunos">Alunos</a>
    <% if (usuarioLogado != null) { %>
        <span class="usuario">Olá, <%= usuarioLogado %></span>
        <a class="btn perigo" href="${pageContext.request.contextPath}/logout">Sair</a>
    <% } else { %>
        <a class="btn secundario" href="${pageContext.request.contextPath}/login">Entrar</a>
    <% } %>
</nav>
