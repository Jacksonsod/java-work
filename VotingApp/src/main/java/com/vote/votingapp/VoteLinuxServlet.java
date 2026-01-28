package com.vote.votingapp;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class VoteLinuxServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false); // Get existing session
        if (session == null || session.getAttribute("user") == null) {
            // User is NOT logged in. Kick them out!
            res.sendRedirect("login.html");
            return; // Stop the code here
        }
        ServletContext ctx = getServletContext();

        // Get global attribute "linuxVotes"
        Integer count = (Integer) ctx.getAttribute("linuxVotes");
        if (count == null) count = 0;

        // Increment and save
        ctx.setAttribute("linuxVotes", count + 1);

        // Redirect to static success page
        res.sendRedirect("success.html");
    }
}