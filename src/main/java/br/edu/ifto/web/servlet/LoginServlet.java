package br.edu.ifto.web.servlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Se já estiver logado, não precisa ver o formulário de novo.
        HttpSession sessaoAtual = request.getSession(false);
        if (sessaoAtual != null && sessaoAtual.getAttribute("usuarioLogado") != null
                && request.getAttribute("erro") == null) {
            response.sendRedirect(request.getContextPath() + "/alunos");
            return;
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/login.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String usuario = request.getParameter("usuario");
        String senha = request.getParameter("senha");

        if ("admin".equals(usuario) && "admin123".equals(senha)) {
            HttpSession sessao = request.getSession();
            sessao.setAttribute("usuarioLogado", usuario);
            response.sendRedirect(request.getContextPath() + "/alunos");
        } else {
            request.setAttribute("erro", "Usuário ou senha inválidos.");
            doGet(request, response);
        }
    }
}
