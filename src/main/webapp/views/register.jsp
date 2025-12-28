
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>register page</title>
</head>
<body style="background-color: navy;">

<h2 style="text-align: center;">|||___WELCOME TO EMPLOYEE REGISTRATION FORM___|||</h2>
<form action="register" method="post" >
<div style="text-align: center;color: red;">

<label>Enter Employee First Name:</label>
<input type="text" name="firstName" placeholder="Enter your first name" required="required"><br><br>
<label>Enter Employee Middle Name:</label>
<input type="text" name="middleName" placeholder="Enter your middle name" required="required"><br><br>
<label>Enter Employee last Name:</label>
<input type="text" name="lastName" placeholder="Enter your last name" required="required"><br><br>
<label>Enter your Age:</label>
<input type="number" name="age" placeholder="Enter your age " required="required"><br><br>
<label>Enter Address:</label>
<input type="text" name="address" placeholder="Enter your address" required="required"><br><br>
<label>Enter your salary:</label>
<input type="number" name="salary" placeholder="Enter your salary" required="required"><br><br>
<label>Enter your Designation:</label>
<input type="text" name="designation" placeholder="Enter your designation" required="required"><br><br>
<label>Enter your Gender:</label>
<input type="radio" name="gender" value="male" required="required">Male
<input type="radio" name="gender" value="female" required="required">Female<br><br>

<input type="submit" value="SIGN UP">


</div>
</form>
</body>
</html>