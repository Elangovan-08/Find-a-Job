package src.com.example.dao;

import java.sql.*;
import src.com.example.model.Job;
import src.com.example.DBConnection;

public class JobDAO {

    public boolean addJob(Job job) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO jobs(name, phone, address, job_type, description) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, job.getName());
            ps.setString(2, job.getPhone());
            ps.setString(3, job.getAddress());
            ps.setString(4, job.getJobType());
            ps.setString(5, job.getDescription());

            status = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}