package com.vote.votingapp;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class VoteJavaServlet extends HttpServlet {
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        ServletContext ctx = getServletContext();
        Integer count = (Integer) ctx.getAttribute("javaVotes");
        if (count == null) count = 0;
        ctx.setAttribute("javaVotes", count + 1);
        res.sendRedirect("success.html");
    }
}