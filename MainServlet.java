package com.example.jk01;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/")
public class MainServlet extends HttpServlet {

    private final DataService service = DataService.getInstance();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
    {
        String action = req.getParameter("page");
        if (action == null) action = "home";

        req.setAttribute("manufacturer", service.getManufacturer());

        switch (action) {
            case "history":
                req.getRequestDispatcher("/history.jsp").forward(req, resp);
                break;

            case "news":
                req.setAttribute("newsList", service.getNewsList());
                req.getRequestDispatcher("/news_list.jsp").forward(req, resp);
                break;

            case "news_detail":
                int newsId = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("newsItem", service.getNewsById(newsId));
                req.getRequestDispatcher("/news_detail.jsp").forward(req, resp);
                break;

            case "models":
                req.setAttribute("laptops", service.getLaptopList());
                req.getRequestDispatcher("/models_list.jsp").forward(req, resp);
                break;

            case "model_detail":
                int modelId = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("laptop", service.getLaptopById(modelId));
                req.getRequestDispatcher("/model_detail.jsp").forward(req, resp);
                break;

            case "home":
            default:
                req.getRequestDispatcher("/home.jsp").forward(req, resp);
                break;
        }
    }
}
