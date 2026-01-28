package com.vote.votingapp;

import jakarta.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    // LOGIN LOGIC
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String u = req.getParameter("username");
        String p = req.getParameter("password");

        // Hardcoded check (In real life, check database)
        if ("admin".equals(u) && "123".equals(p)) {
            // 1. Create a Session
            HttpSession session = req.getSession();
            // 2. Mark user as "logged in"
            session.setAttribute("user", u);
            // 3. Send to voting page
            res.sendRedirect("index.html");
        } else {
            // Login failed
            res.sendRedirect("login.html");
        }
    }

    // LOGOUT LOGIC
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate(); // Destroy session
        }
        res.sendRedirect("login.html");
    }
}