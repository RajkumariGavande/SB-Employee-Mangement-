<%@page import="java.util.List"%>
<%@page import="com.cjc.app.model.Employee"%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<script type="text/javascript">
function deleteData(){
	alert('Deleting Date...!');
	document.myForm.action="delete";
	document.myForm.submit();
}
function editData(){
	alert('Editing Data...!')
	document.myForm.action="edit";
	document.myForm.submit();
	
}
</script>

</head>
<body >

<h1 align="center">WELCOME TO SUCCESS PAGE...!</h1>
   <hr>
 <% List<Employee> empList=(List<Employee>)request.getAttribute("data");%>

 <form name="myForm">
  <div align="center">
  <table border="2px">
   <thead>
   <tr>
   <th>select</th>
   <th>EmpId</th>
   <th>FirstName</th>
   <th>LastName</th>
   <th>Address</th>
   <th>Designation</th>
   <th>Age</th>
   <th>Salary</th>
   <th>Gender</th>
   </tr>
   </thead>
   
   <tbody>
   <%for(Employee emp:empList)  {%>
   <tr>
   <td><input type="radio" name="eid" value="<%=emp.getEid()%>"></td>
   <td><%=emp.getEid()%></td>
    <td><%=emp.getFirstName()%></td>
     <td><%=emp.getLastName()%></td>
      <td><%=emp.getAddress()%></td>
       <td><%=emp.getDesignation()%></td>
        <td><%=emp.getAge()%></td>
        <td><%=emp.getSalary()%></td>
         <td><%=emp.getGender()%></td>
   </tr>
   <%} %>
   </tbody>
   </table>
   <br>
   <br>
  <button onclick="editData()">EDIT</button>
 <button onclick="deleteData()">DELETE</button>
  </div>
 </form>
</body>
</html>