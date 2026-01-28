package com.vote.votingapp;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.*;
import java.io.IOException;

public class VoteJavaServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {

        // --- SECURITY CHECK START ---
        HttpSession session = req.getSession(false); // Get existing session
        if (session == null || session.getAttribute("user") == null) {
            // User is NOT logged in. Kick them out!
            res.sendRedirect("login.html");
            return; // Stop the code here
        }
        // --- SECURITY CHECK END ---

        // Normal Voting Logic
        ServletContext ctx = getServletContext();
        Integer count = (Integer) ctx.getAttribute("javaVotes");
        if (count == null) count = 0;
        ctx.setAttribute("javaVotes", count + 1);
        res.sendRedirect("success.html");
    }
}