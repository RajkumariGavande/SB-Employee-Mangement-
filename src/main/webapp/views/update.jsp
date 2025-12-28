<%@page import="com.cjc.app.model.Employee"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Update page</title>
</head>
<body style="background-color: navy;">

<h2 style="text-align: center;">|||___WELCOME TO EMPLOYEE UPDATION FORM___|||</h2>
<form action="update" method="post" >
<div style="text-align: center;color: red;">

<%Employee emp=(Employee)request.getAttribute("data");%>
<label>Employee Id</label>
<input type="hidden" name="eid" value="<%=emp.getEid()%>">
<label>Enter Employee First Name:</label>
<input type="text" name="firstName" value="<%=emp.getFirstName()%>" required="required"><br><br>
<label>Enter Employee last Name:</label>
<input type="text" name="lastName" value="<%=emp.getLastName()%>" required="required"><br><br>
<label>Enter your Age:</label>
<input type="number" name="age" value="<%=emp.getAge()%>" required="required"><br><br>
<label>Enter Address:</label>
<input type="text" name="address" value="<%=emp.getAddress()%>" required="required"><br><br>
<label>Enter your salary:</label>
<input type="number" name="salary" value="<%=emp.getSalary()%>" required="required"><br><br>
<label>Enter your Designation:</label>
<input type="text" name="designation" value="<%=emp.getDesignation()%>" required="required"><br><br>
<label>Enter your Gender:</label>
<input type="text" name="gender" value="<%=emp.getGender()%>" required="required">
<br><br>

<input type="submit" value="UPDATE">


</div>
</form>
</body>
</html>