<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Login For E-note</title>
<style>
/* --- Global Reset and Setup --- */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: Arial, sans-serif;
    background-color: #3f51b5; /* Plain blue background */
    display: flex;
    flex-direction: column;
    align-items: center;
    min-height: 100vh;
    padding: 0;
}

/* --- Header Section (Matching Register Page) --- */
.header {
    width: 100%;
    background-color: #1a237e; /* Darker blue for the header bar */
    color: white;
    padding: 15px 0;
    text-align: center;
    font-size: 24px;
    font-weight: bold;
    margin-bottom: 30px; /* Space above the container */
}

/* --- Container (The White Card) --- */
.container {
    background-color: #ffffff;
    padding: 30px;
    border-radius: 8px; /* Simple border radius */
    width: 90%;
    max-width: 380px; /* Slightly narrower for a login form */
}

/* --- Heading --- */
h1 {
    text-align: center;
    color: #333;
    margin-bottom: 25px;
    font-size: 24px;
    font-weight: normal;
}

/* --- Form Elements --- */
.form-group {
    margin-bottom: 15px;
}

label {
    display: block;
    margin-bottom: 5px;
    color: #555;
    font-weight: bold;
    font-size: 14px;
}

input[type="text"], 
input[type="password"] {
    width: 100%;
    padding: 10px;
    border: 1px solid #ccc; /* Simple, single border */
    border-radius: 4px;
    outline: none;
    font-size: 15px;
    background-color: white;
}

input[type="text"]:focus, 
input[type="password"]:focus {
    border-color: #3f51b5; /* Blue focus border */
    box-shadow: none; /* No shadow */
}

/* --- Submit Button --- */
input[type="submit"] {
    width: 100%;
    background-color: #3f51b5; /* Plain blue background */
    color: white;
    border: none;
    padding: 12px;
    border-radius: 4px;
    margin-top: 20px;
    cursor: pointer;
    font-size: 16px;
    font-weight: bold;
}

input[type="submit"]:hover {
    background-color: #1a237e; /* Simple darker blue on hover */
}

/* --- Register Link --- */
.register-link {
    text-align: center;
    margin-top: 20px;
    color: #666;
    font-size: 14px;
}

.register-link a {
    color: #3f51b5; /* Blue link color */
    text-decoration: none;
    font-weight: bold;
}

.register-link a:hover {
    color: #1a237e;
    text-decoration: underline;
}

</style>
</head>
<body>
    <div class="header">
        E-Note Management System
    </div>
    <div class="container">
        <h1>Login to E-note</h1>${loginCedErr}
        <form action="Login" method="post">
            <div class="form-group">
                <label>Username</label>
                <input type="text" name="username" >
            </div>
            
            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" >
            </div>
            
            <input type="submit" value="Login">
        </form>
        <p class="register-link">Don't have an account? <a href="Register.jsp">Register here</a></p>
        <p class="register-link">Login as Admin :] <a href="AdminLogin.jsp">Admin Login</a></p>
    </div>
</body>
</html>