package br.edu.ifto.web.filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Protege as rotas de alunos: só deixa passar quem fez login.
 * Quem não estiver logado é redirecionado para a página de login.
 */
@WebFilter(urlPatterns = {"/alunos", "/alunos/*"})
public class AutenticacaoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;

        HttpSession sessao = request.getSession(false);
        boolean logado = sessao != null && sessao.getAttribute("usuarioLogado") != null;

        if (logado) {
            chain.doFilter(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/login?acesso=negado");
        }
    }
}
