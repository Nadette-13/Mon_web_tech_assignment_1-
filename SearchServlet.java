package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String query = req.getParameter("q");

        if (query == null || query.trim().isEmpty()) {
            resp.sendRedirect("index.html");
            return;
        }

        String googleSearchUrl = "https://www.google.com/search?q=" + java.net.URLEncoder.encode(query, "UTF-8");
        resp.sendRedirect(googleSearchUrl);
    }
}
