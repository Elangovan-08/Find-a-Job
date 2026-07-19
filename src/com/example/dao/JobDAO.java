package com.example.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.example.model.Job;
import com.example.DBConnection;

public class JobDAO {

    // ✅ ADD JOB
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

    // ✅ GET JOBS (SEARCH)
    public List<Job> getJobs(String address) {
        List<Job> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String sql;
            PreparedStatement ps;

            if (address != null && !address.isEmpty()) {
                sql = "SELECT * FROM jobs WHERE address LIKE ?";
                ps = con.prepareStatement(sql);
                ps.setString(1, "%" + address + "%");
            } else {
                sql = "SELECT * FROM jobs";
                ps = con.prepareStatement(sql);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setName(rs.getString("name"));
                job.setPhone(rs.getString("phone"));
                job.setAddress(rs.getString("address"));
                job.setJobType(rs.getString("job_type"));
                job.setDescription(rs.getString("description"));
                list.add(job);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ❌ DELETE JOB (👉 ADD THIS)
    public boolean deleteJob(String phone) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM jobs WHERE phone=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, phone);

            int rows = ps.executeUpdate();
            System.out.println("Deleted rows = " + rows);

            status = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}