<!DOCTYPE html>
<html>
<head>
<title>Post Job</title>

<style>
body {
    font-family: 'Segoe UI';
    margin: 0;
    background: #f4f6f9;
}

.header {
    background: #4CAF50;
    padding: 15px;
    color: white;
    text-align: center;
}

.container {
    width: 400px;
    margin: 40px auto;
    background: white;
    padding: 25px;
    border-radius: 10px;
    box-shadow: 0 5px 15px rgba(0,0,0,0.2);
}

input, select, textarea {
    width: 100%;
    padding: 10px;
    margin: 8px 0;
    border-radius: 5px;
    border: 1px solid #ccc;
}

button {
    width: 100%;
    padding: 10px;
    background: #4CAF50;
    color: white;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

.logout {
    float: right;
    color: white;
    text-decoration: none;
}
</style>

</head>

<body>

<div class="header">
    Worker Finder
    <a class="logout" href="login.jsp">Logout</a>
</div>

<div class="container">
    <h2>Post Your Requirement</h2>

    <form action="postJob" method="post">
        <input type="text" name="name" placeholder="Your Name" required>
        <input type="text" name="phone" placeholder="Phone Number" required>
        <input type="text" name="address" placeholder="Address" required>

        <select name="jobType" required>
            <option>Driver</option>
            <option>Electrician</option>
            <option>Plumber</option>
            <option>Carpenter</option>
            <option>Cleaner</option>
            <option>Painter</option>
        </select>

        <textarea name="description" placeholder="Describe your job"></textarea>

        <button>Post Job</button>
    </form>
</div>

</body>
</html>
