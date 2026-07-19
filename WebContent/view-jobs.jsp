<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.example.model.Job" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Jobs</title>

<style>
body {
    font-family: Arial;
    background: #f4f6f9;
    margin: 0;
    padding: 20px;
}

.container {
    width: 80%;
    margin: auto;
}

h2 {
    text-align: center;
}

.card {
    background: white;
    padding: 15px;
    margin-bottom: 15px;
    border-radius: 10px;
    box-shadow: 0 3px 8px rgba(0,0,0,0.1);
    position: relative;
}

/* DELETE BUTTON */
.delete-btn {
    position: absolute;
    top: 10px;
    right: 10px;
    background: red;
    color: white;
    padding: 5px 10px;
    border-radius: 5px;
    text-decoration: none;
    font-size: 14px;
}

.delete-btn:hover {
    background: darkred;
}

/* SEARCH BAR */
.search-box {
    text-align: center;
    margin-bottom: 20px;
}

.search-box input {
    padding: 8px;
    width: 250px;
}

.search-box button {
    padding: 8px 12px;
}

/* ADD BUTTON */
.add-btn {
    position: fixed;
    bottom: 30px;
    right: 30px;
    background: #28a745;
    color: white;
    font-size: 30px;
    padding: 15px 20px;
    border-radius: 50%;
    text-decoration: none;
    box-shadow: 0 5px 10px rgba(0,0,0,0.3);
}

.add-btn:hover {
    background: #218838;
}
</style>

</head>

<body>

<div class="container">

<h2>Available Jobs</h2>

<!-- 🔍 SEARCH -->
<div class="search-box">
<form method="get" action="viewJobs">
    <input type="text" name="search" placeholder="Search by address">
    <button type="submit">Search</button>
</form>
</div>

<%
List<Job> list = (List<Job>) request.getAttribute("jobList");

if (list != null && !list.isEmpty()) {
    for (Job job : list) {
%>

<div class="card">

    <!-- ❌ DELETE BUTTON -->
    <a href="deleteJob?phone=<%=job.getPhone()%>"
       class="delete-btn"
       onclick="return confirm('Are you sure to delete?')">
       Delete
    </a>

    <h3><%= job.getJobType() %></h3>
    <p><b>Name:</b> <%= job.getName() %></p>
    <p><b>Phone:</b> <%= job.getPhone() %></p>
    <p><b>Address:</b> <%= job.getAddress() %></p>
    <p><b>Description:</b> <%= job.getDescription() %></p>

</div>

<%
    }
} else {
%>
<p style="text-align:center;">No jobs found</p>
<%
}
%>

</div>

<!-- ➕ ADD BUTTON -->
<a href="post-job.jsp" class="add-btn">+</a>

</body>
</html>