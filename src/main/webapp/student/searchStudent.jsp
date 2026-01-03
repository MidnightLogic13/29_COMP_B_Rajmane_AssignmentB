<html>
<head>
    <title>Search Student</title>
</head>
<body>

<h2>Search Student by Roll No</h2>

<form action="<%= request.getContextPath() %>/searchStudent" method="get">

    Roll No: <input type="number" name="roll" required>
    <input type="submit" value="Search">
</form>

<p>${msg}</p>

</body>
</html>
