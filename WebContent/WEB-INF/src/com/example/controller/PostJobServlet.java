package src.com.example.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

import src.com.example.dao.JobDAO;
import src.com.example.model.Job;

@WebServlet("/postJob")
public class PostJobServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        Job job = new Job();

        job.setName(request.getParameter("name"));
        job.setPhone(request.getParameter("phone"));
        job.setAddress(request.getParameter("address"));
        job.setJobType(request.getParameter("jobType"));
        job.setDescription(request.getParameter("description"));

        JobDAO dao = new JobDAO();

        if (dao.addJob(job)) {
            response.sendRedirect("success.jsp");
        } else {
            response.getWriter().println("Error");
        }
    }
}