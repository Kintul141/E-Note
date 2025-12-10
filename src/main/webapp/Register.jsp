<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Register | E-Note</title>
<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: Arial, sans-serif; /* Simplified font */
    background-color: #3f51b5; /* Plain blue background */
    display: flex;
    flex-direction: column; /* Allows header and content to stack */
    align-items: center;
    min-height: 100vh;
    padding: 0; /* Remove body padding */
}

/* New Header Section - Inspired by the provided image */
.header {
    width: 100%;
    background-color: #1a237e; /* Darker blue for a clear header bar */
    color: white;
    padding: 15px 0;
    text-align: center;
    font-size: 24px;
    font-weight: bold;
}

.container {
    background-color: #ffffff;
    padding: 30px; /* Reduced padding for a simpler look */
    margin-top: 30px; /* Space below the header */
    border-radius: 8px; /* Slightly reduced border radius */
    /* Removed all box-shadow for a sober look */
    width: 90%;
    max-width: 420px;
    position: relative;
    overflow: hidden;
}

h1 {
    text-align: center;
    color: #333; /* Simple dark text color */
    margin-bottom: 25px; /* Reduced margin */
    font-size: 24px; /* Reduced font size */
    font-weight: normal; /* Less bold for a sober look */
}

.form-group {
    margin-bottom: 15px; /* Reduced margin */
}

label {
    display: block;
    margin-bottom: 5px; /* Reduced margin */
    color: #555; /* Simple dark text color */
    font-weight: bold;
    font-size: 14px;
}

input[type="text"], 
input[type="email"], 
input[type="password"] {
    width: 100%;
    padding: 10px; /* Reduced padding */
    border: 1px solid #ccc; /* Simple, single border */
    border-radius: 4px; /* Simpler border radius */
    outline: none;
    /* Removed transition */
    font-size: 15px;
    background-color: white; /* Plain white background */
}

input[type="text"]:focus, 
input[type="email"]:focus, 
input[type="password"]:focus {
    border-color: #3f51b5; /* Blue focus border */
    background-color: #ffffff;
    box-shadow: none; /* Removed focus shadow */
}

input[type="submit"] {
    width: 100%;
    background-color: #3f51b5; /* Plain blue background */
    color: white;
    border: none;
    padding: 12px; /* Adjusted padding */
    border-radius: 4px; /* Simpler border radius */
    margin-top: 20px; /* Adjusted margin */
    cursor: pointer;
    font-size: 16px;
    font-weight: bold;
    /* Removed all transition and box-shadow */
}

input[type="submit"]:hover {
    background-color: #1a237e; /* Simple color change on hover */
    transform: none; /* Removed transform */
    box-shadow: none; /* Removed hover shadow */
}

input[type="submit"]:active {
    transform: none; /* Removed transform */
}

.login-link {
    text-align: center;
    margin-top: 20px; /* Adjusted margin */
    color: #666;
    font-size: 14px;
}

.login-link a {
    color: #3f51b5; /* Blue link color */
    text-decoration: none;
    font-weight: bold;
    /* Removed transition */
}

.login-link a:hover {
    color: #1a237e; /* Darker blue on hover */
    text-decoration: underline;
}

/* Removed animation for container */
.container {
    animation: none;
}

/* Responsive design */
@media (max-width: 480px) {
    .container {
        padding: 20px;
    }
    
    h1 {
        font-size: 20px;
    }
}
</style>
</head>
<body>
<div class="header">
   Welcome to E-Note  	
</div>
<div class="container">
    <h1>Register for E-Note</h1> ${dbErr}
    <form action="Register" method="post">
        <div class="form-group">
            <label>User Name ${usernameErr}</label>
            <input type="text" name="username" >
        </div>

        <div class="form-group">
            <label>Name ${nameErr}</label>
            <input type="text" name="name" >
        </div>

        <div class="form-group">
            <label>Email ${emailErr}</label>
            <input type="text" name="email">
        </div>

        <div class="form-group">
            <label>Phone Number ${phoneErr}</label>
            <input type="text" name="phone">
        </div>

        <div class="form-group">
            <label>Password</label>${passwordErr}
            <input type="password" name="password">
        </div>

        <input type="submit" value="Register">
    </form>
    <p class="login-link">Already have an account? <a href="Login.jsp">Login here</a></p>
</div>
</body>
</html>