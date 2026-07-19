package com.example.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.List;

import com.example.dao.JobDAO;
import com.example.model.Job;

@WebServlet("/viewJobs")   // ✅ IMPORTANT (small v)
public class ViewJobsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String search = request.getParameter("search");

        JobDAO dao = new JobDAO();
        List<Job> list = dao.getJobs(search);

        request.setAttribute("jobList", list);

        RequestDispatcher rd = request.getRequestDispatcher("view-jobs.jsp");
        rd.forward(request, response);
    }
}