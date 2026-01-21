package com.vote.votingapp;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class ResetServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        getServletContext().removeAttribute("javaVotes");
        getServletContext().removeAttribute("linuxVotes");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><head><link rel='stylesheet' href='style.css'></head><body>");

        // Nav
        out.println("<div class='nav'>");
        out.println("<a href='index.html'>Start New Poll</a>");
        out.println("</div>");

        // Content
        out.println("<div class='container'>");
        out.println("<h1 style='color:red;'>System Reset</h1>");
        out.println("<p>All votes have been cleared.</p>");
        out.println("<a href='index.html'><button>Start Over</button></a>");
        out.println("</div>");

        out.println("</body></html>");
    }
}