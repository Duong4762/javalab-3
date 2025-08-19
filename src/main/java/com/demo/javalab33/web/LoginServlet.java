package com.demo.javalab33.web;


import com.demo.javalab33.dao.AccountDao;
import com.demo.javalab33.model.Account;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AccountDao accountDao;

    public void init() {
        accountDao = new AccountDao();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Account account = accountDao.loginUser(username, password);

            if (account != null) {
                HttpSession session = request.getSession();
                session.setAttribute("account", account);
                session.setAttribute("username", account.getUsername());
                session.setAttribute("customerId", account.getCustomerId());
                response.sendRedirect(request.getContextPath() + "/selectBook.jsp");
            } else {
                request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Có lỗi xảy ra trong quá trình đăng nhập!");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}
