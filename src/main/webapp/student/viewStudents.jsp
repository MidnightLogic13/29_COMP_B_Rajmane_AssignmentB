<%@ page import="java.util.ArrayList, com.student.Student" %>

<html>
<head>
    <title>View Students</title>
</head>
<body>

<h2>Student List</h2>

<table border="1">
<tr>
    <th>Roll No</th>
    <th>Name</th>
    <th>Branch</th>
    <th>CGPA</th>
    <th>Action</th>
</tr>

<%
ArrayList<Student> students =
    (ArrayList<Student>) request.getAttribute("students");

if (students != null) {
    for (Student s : students) {
%>
<tr>
    <td><%= s.getRollNo() %></td>
    <td><%= s.getName() %></td>
    <td><%= s.getBranch() %></td>
    <td><%= s.getCgpa() %></td>
    <td>
        <form action="<%= request.getContextPath() %>/deleteStudent" method="post">

            <input type="hidden" name="roll" value="<%= s.getRollNo() %>">
            <input type="submit" value="Delete">
        </form>
    </td>
</tr>
<%
    }
}
%>

</table>

<br>
<a href="student/addStudent.jsp">Add Student</a>

</body>
</html>
