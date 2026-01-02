package com.example.lab;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AreaCheckServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        long startTime = System.nanoTime();
        String sx = req.getParameter("x");
        String sy = req.getParameter("y");
        String sr = req.getParameter("r");
        double x=0; double y=0; double r=0;
        boolean inside = false;

        try {
            x = Double.parseDouble(sx);
            y = Double.parseDouble(sy);
            r = Double.parseDouble(sr);
        } catch (Exception e) {
            req.setAttribute("error", "Некорректные данные: X, Y, R должны быть числами.");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }

        if (x < -3 || x > 5) {
            req.setAttribute("error", "Х должен быть от -3 до 5!");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }

        if (y < -3 || y > 3) {
            req.setAttribute("error", "Y должен быть от -3 до 3!");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }

        if (r < 1 || r > 5) {
            req.setAttribute("error", "R должен быть от 1 до 5");
            req.getRequestDispatcher("/index.jsp").forward(req, resp);
            return;
        }

        boolean inRectangle = isInRectangle(-r, 0, -r, 0, x, y);
        boolean inTriangle = isInTriangle(0, r, -r, 0, x, y);
        boolean inSector = isInSector(r, x, y);
        inside = inRectangle || inSector || inTriangle;



        long executionTime = (System.nanoTime() - startTime);
        String serverTime = LocalDateTime.now().toString();

        Data data = new Data(x, y, r, inside, executionTime, serverTime);
        HttpSession session = req.getSession();
        List<Data> results = (List<Data>) session.getAttribute("results");
        if (results == null) {
            results = new ArrayList<Data>();
        }
        results.add(0, data);
        session.setAttribute("results", results);

        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    private static boolean isInRectangle(double x1, double x2, double y1, double y2, double xR, double yR){
        return x1 <= xR && xR <= x2 && y1 <= yR && yR <= y2;
    }

    private static boolean isInTriangle(double x1, double x2, double y1, double y2, double xR, double yR){
        return isInRectangle(x1, x2, y1, y2, xR, yR) && (x2 == xR | -yR / (x2 - xR) <= -y1 / x2);
    }

    private static boolean isInSector(double r, double xR, double yR){
        return xR * xR + yR * yR <= r * r && xR <= 0 && yR >= 0;
    }

}
