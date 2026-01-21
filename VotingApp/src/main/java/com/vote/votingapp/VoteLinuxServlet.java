package com.vote.votingapp;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class VoteLinuxServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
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