package com.example.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

import com.example.dao.JobDAO;

@WebServlet("/deleteJob")
public class DeleteJobServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String phone = request.getParameter("phone");

        JobDAO dao = new JobDAO();
        dao.deleteJob(phone);

        response.sendRedirect("viewJobs");
    }
}