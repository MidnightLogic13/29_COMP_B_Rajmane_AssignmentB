<html>
<head><title>Add Student</title></head>
<body>
<h2>Add Student</h2>

<form action="../addStudent" method="post">
Name: <input type="text" name="name"><br><br>
Roll No: <input type="number" name="roll"><br><br>
Branch: <input type="text" name="branch"><br><br>
CGPA: <input type="text" name="cgpa"><br><br>
<input type="submit" value="Add Student">
</form>

<p style="color:green">${msg}</p>
<p style="color:red">${error}</p>

<a href="<%= request.getContextPath() %>/viewStudents">View All Students</a>

</body>
</html>
