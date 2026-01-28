package com.vote.votingapp;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

public class ResultServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false); // Get existing session
        if (session == null || session.getAttribute("user") == null) {
            // User is NOT logged in. Kick them out!
            res.sendRedirect("login.html");
            return; // Stop the code here
        }
        ServletContext ctx = getServletContext();

        // 1. Retrieve votes
        Integer javaCount = (Integer) ctx.getAttribute("javaVotes");
        Integer linuxCount = (Integer) ctx.getAttribute("linuxVotes");

        if (javaCount == null) javaCount = 0;
        if (linuxCount == null) linuxCount = 0;

        // 2. Determine who is winning for styling
        String javaClass = "score-card";
        String linuxClass = "score-card";

        if (javaCount > linuxCount) {
            javaClass += " winner";
        } else if (linuxCount > javaCount) {
            linuxClass += " winner";
        }

        // 3. Generate the HTML Page
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'><head>");
        out.println("<title>Live Results</title>");
        // IMPORTANT: Link the CSS file here
        out.println("<link rel='stylesheet' href='style.css'>");
        out.println("</head><body>");

        // Navigation Bar
        out.println("<div class='nav'>");
        out.println("<a href='index.html'>Vote Again</a>");
        out.println("<a href='results'>View Results</a>");
        out.println("<a href='reset'>Reset System</a>");
        out.println("<a href='auth' style='float:right; color:#ff4d4d;'>Logout</a>");
        out.println("</div>");

        // Main Container
        out.println("<div class='container'>");
        out.println("<h1>Live Standings</h1>");

        // Scoreboard Section
        out.println("<div class='score-board'>");

        // Java Card
        out.println("<div class='" + javaClass + "'>");
        out.println("<h3>Java</h3>");
        out.println("<div class='score java-score'>" + javaCount + "</div>");
        out.println("</div>"); // end card

        // Linux Card
        out.println("<div class='" + linuxClass + "'>");
        out.println("<h3>Linux</h3>");
        out.println("<div class='score linux-score'>" + linuxCount + "</div>");
        out.println("</div>"); // end card

        out.println("</div>"); // end board
        out.println("</div>"); // end container

        out.println("</body></html>");
    }
}